package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProcuringEntity
{
    @JsonProperty("name")
    private String seaoName;

    @JsonProperty("id")
	private String seaoPartyId;

    public ProcuringEntity()
    {
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoPartyId()
    {
        return seaoPartyId;
    }
    
    public void setSeaoName(String seaoName)
    {
		this.seaoName = seaoName;
	}

	public void setSeaoPartyId(String seaoPartyId)
	{
		this.seaoPartyId = seaoPartyId;
	}
}