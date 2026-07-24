package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Supplier
{
    @JsonProperty("name")
    private String seaoName;

    @JsonProperty("id")
	private String seaoId;

    public Supplier()
    {
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoId()
    {
        return seaoId;
    }
    
    public void setSeaoName(String seaoName)
    {
		this.seaoName = seaoName;
	}

	public void setSeaoId(String seaoId)
	{
		this.seaoId = seaoId;
	}
}