package ca.octom8.data_ingester.Model;

import org.springframework.beans.factory.annotation.Autowired;

import ca.octom8.data_ingester.Config.ApplicationConfig;

public class Resource
{
    @Autowired
    private ApplicationConfig config;

    private String id;

    private String name;

    private String format;

    public Resource(String id, String name, String format)
    {
       this.id = id;
       this.name = name;
       this.format = format;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getFormat()
    {
        return this.format;
    }
}
