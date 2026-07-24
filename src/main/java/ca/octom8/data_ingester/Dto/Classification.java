package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Classification
{
    @JsonProperty("id")
    private String classId;

    @JsonProperty("description")
	private String description;

    public Classification() 
    {
    }

    public String getClassId()
    {
        return classId;
    }

    public String getDescription()
    {
        return description;
    }
    
    public void setClassId(String classId)
    {
		this.classId = classId;
	}

	public void setDescription(String description)
	{
		this.description = description;
	}
}