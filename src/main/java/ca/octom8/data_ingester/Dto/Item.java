package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Item
{
    @JsonProperty("id")
    private String seaoId;

    @JsonProperty("description")
	private String seaoDescription;

    @JsonProperty("classification")
    private Classification classification;

    public Item()
    {
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getSeaoDescription()
    {
        return seaoDescription;
    }

    public Classification getClassification()
    {
        return classification;
    }

    public void setSeaoId(String seaoId)
    {
		this.seaoId = seaoId;
	}

	public void setSeaoDescription(String seaoDescription)
	{
		this.seaoDescription = seaoDescription;
	}

	public void setClassification(Classification classification)
	{
		this.classification = classification;
	}
}