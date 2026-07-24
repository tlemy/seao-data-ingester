package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public class Tag
{
    private String tagName;

	public Tag()
    {
    }

	@JsonCreator
	public Tag(String tagName)
	{
		this.tagName = tagName;
	}

    @JsonValue
    public String getTagName()
    {
        return tagName;
    }
    
    public void setTagName(String tagName)
    {
		this.tagName = tagName;
	}
}