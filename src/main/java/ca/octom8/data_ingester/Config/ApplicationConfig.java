package ca.octom8.data_ingester.Config;

import java.io.FileInputStream;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

public class ApplicationConfig
{
    private String loaderSeaoUrl;

    private String loaderDownloadPath;

    private int loaderLastLoadYear;

    private int loaderLastLoadMonth;

    private int loaderLastLoadWeek;

    private String loaderItemClassName;

    private String loaderIdAttributeName;

    private String loaderUrlAttributeName;

    private String loaderFormatAttributeName;
    
    private String version;
    
    public ApplicationConfig(String filename)
    {
    	Properties props = new Properties();
    	
    	try (FileInputStream fis = new FileInputStream(filename))
    	{
    		props.load(fis);
    		
    		loaderSeaoUrl = props.getProperty("data.loader.seao-url");
            loaderLastLoadYear = Integer.parseInt(props.getProperty("data.loader.last-load-year", "0"));
            loaderLastLoadMonth = Integer.parseInt(props.getProperty("data.loader.last-load-month", "0"));
            loaderLastLoadWeek = Integer.parseInt(props.getProperty("data.loader.last-load-week", "0"));
    		loaderDownloadPath = props.getProperty("data.loader.download-path");
    		loaderItemClassName = props.getProperty("data.loader.item.class-name");
            loaderIdAttributeName = props.getProperty("data.loader.attribute.id-name");
    		loaderUrlAttributeName = props.getProperty("data.loader.attribute.url-name");
    		loaderFormatAttributeName = props.getProperty("data.loader.attribute.format-name");
    		version = props.getProperty("data.seao.version");
    	}
    	catch (Exception e)
    	{
    		System.out.println(e.getMessage());
    	}
    }

    public String getLoaderSeaoUrl()
    {
        return loaderSeaoUrl;
    }

    public String getLoaderDownloadPath()
    {
        return loaderDownloadPath;
    }

    public int getLoaderLastLoadYear()
    {
        return loaderLastLoadYear;
    }

    public int getLoaderLastLoadMonth()
    {
        return loaderLastLoadMonth;
    }

    public int getLoaderLastLoadWeek()
    {
        return loaderLastLoadWeek;
    }

    public String getLoaderItemClassName()
    {
        return loaderItemClassName;
    }

    public String getLoaderIdAttributeName()
    {
        return loaderIdAttributeName;
    }

    public String getLoaderUrlAttributeName()
    {
        return loaderUrlAttributeName;
    }

    public String getLoaderFormatAttributeName()
    {
        return loaderFormatAttributeName;
    }

	public String getVersion()
	{
		return version;
	}
}
