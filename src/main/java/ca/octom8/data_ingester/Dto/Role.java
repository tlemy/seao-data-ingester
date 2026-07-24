package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Role
{
	@JsonProperty("tagName")
    private String tagName;

	public Role(String tagName)
    {
        this.tagName = tagName;
    }

    public String getTagName()
    {
        return tagName;
    }
    
    public void setTagName(String tagName)
    {
		this.tagName = tagName;
	}
}