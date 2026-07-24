package ca.octom8.data_ingester.Loader;

import org.springframework.stereotype.Component;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import ca.octom8.data_ingester.Client.SeaoClient;
import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Model.Resource;

import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;

@Component
public class Loader
{
    private ApplicationConfig config;

    private SeaoClient client;

    private String title;

    public Loader(ApplicationConfig config, SeaoClient client)
    {
        this.config = config;
        this.client = client;
    }
    
    public String getTitle()
    {
        return this.title;
    }

    Document loadListPage()
    {
        try
        {
            Document doc = Jsoup.connect(config.getLoaderSeaoUrl()).get();
            title = doc.title();

            return doc;
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    Document loadResourcePage(Resource resource)
    {
        try 
        {
            Document doc = Jsoup.connect(String.format("%s/resource/%s", config.getLoaderSeaoUrl(), resource.getId())).get();
            title = doc.getElementsByClass("page-heading").text();
            
            return doc;
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    String retrieveResourceContentDownloadLink(Resource resource)
    {
        Document doc = loadResourcePage(resource);
        Elements list = doc.getElementsByAttribute("download");
        
        return list.get(0).attribute(config.getLoaderUrlAttributeName()).getValue();
    }
    
    public List<Resource> retriveFileList()
    {
        Document doc = loadListPage();
        List<Resource> files = new LinkedList<>();
        Elements list = doc.getElementsByClass(config.getLoaderItemClassName());

        for (Element elem : list.asList())
        {
            String id = elem.attribute(config.getLoaderIdAttributeName()).getValue();
            Element item = elem.getElementsByClass("heading").asList().get(0);
            String name = item.attribute("title").getValue();
            String format = item.child(0).attribute(config.getLoaderFormatAttributeName()).getValue();
            Resource resource = new Resource(id, name, format);

            files.add(resource);
        }

        return files;
    }

    public Path downloadFileForResource(String filename, String url)
    {
    	HttpResponse<byte[]> response = client.makeHttpRequest(url);

        if (response != null && response.statusCode() >= 200 && response.statusCode() < 300)
        {
            Path target = Path.of(config.getLoaderDownloadPath() + filename);

            try
            {
            	Files.deleteIfExists(target);
            	
                if (null != Files.createFile(target))
                {
                    return Files.write(target, response.body());
                }
            } 
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }
        }
        return null;
    }
}