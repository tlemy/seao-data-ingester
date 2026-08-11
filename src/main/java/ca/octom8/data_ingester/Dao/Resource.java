package ca.octom8.data_ingester.Dao;

import java.nio.file.Path;

public class Resource
{
	private int id;
	
	private String seaoId;

    private String name;

    private String format;
    
	private Path path;

    public Resource(String seaoId, String name, String format)
    {
    	this.seaoId = seaoId;
        this.name = name;
        this.format = format;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getName()
    {
        return name;
    }

    public String getFormat()
    {
        return format;
    }

	public int getId()
	{
		return id;
	}
	
	public Path getPath()
	{
		return path;
	}
	
	public void setPath(Path path)
	{
		this.path = path;
	}
}