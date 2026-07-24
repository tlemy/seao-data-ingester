package ca.octom8.data_ingester.Loader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import ca.octom8.data_ingester.Client.SeaoClient;
import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dto.Release;
import ca.octom8.data_ingester.Model.Resource;

public class LoaderTest
{
    private static final String TITLE = "Système électronique d'appel d'offres (SEAO) - Jeu de données - Données Québec";

    private static final String ID = "2c142b5e-44d0-478a-b5fb-1fd750eac8cf";

    private static final String NAME = "hebdo_20260706_20260712.json";

    private static final String FORMAT = "json";
    
    private static Loader loader;

    private static Resource resource;

    private static List<Resource> list;

    private static String downloadLink;

    private static String json;

    private static Release release;
    
    @BeforeAll
    public static void init()
    {
    	ApplicationConfig config = new ApplicationConfig("src/test/resources/application.properties");
        SeaoClient client = new SeaoClient();
    	loader = new Loader(config, client);
    	resource = new Resource(ID, NAME, FORMAT);
    	list = loader.retriveFileList();;
        downloadLink = loader.retrieveResourceContentDownloadLink(resource);
    }
    
    @Test
    public void whenLoadListPage_documentNotNull()
    {
        assertTrue(null != loader.loadListPage());
        assertEquals(TITLE, loader.getTitle());
    }

    @Test
    public void whenLoadResourcePage_documentNotNull()
    {
        assertTrue(null != loader.loadResourcePage(resource));
        assertEquals(NAME, loader.getTitle());
    }

    @Test
    public void whenRetrieveResourceFileList_fileListNotEmpty()
    {
        assertTrue(0 < list.size());
    }

    @Test
    public void whenRetrieveResourceContentDownloadLink_validLink()
    {
        assertTrue(downloadLink.endsWith("download/" + NAME));
    }

    @Test
    public void whenDownloadFileForResource_fileDownloaded() throws IOException, InterruptedException
    {
    	Path path = loader.downloadFileForResource(NAME, downloadLink);
        
    	assertTrue(path != null);
    }
}
