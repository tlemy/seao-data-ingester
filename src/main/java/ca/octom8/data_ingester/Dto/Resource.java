package ca.octom8.data_ingester.Dto;

public class Resource
{
    private String seaoId;

    private String name;

    private String format;

    public Resource(String seaoId, String name, String format)
    {
       this.seaoId = seaoId;
       this.name = name;
       this.format = format;
    }

    public String getSeaoId()
    {
        return this.seaoId;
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
