package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Item
{
    @JsonProperty("id")
    private String seaoId;

    @JsonProperty("description")
	private String seaoDescription;

    @JsonProperty("classId")
    private String classId;

    @JsonProperty("classDesc")
    private String classDesc;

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

    public String getClassId()
    {
        return classId;
    }

    public String getClassDesc()
    {
        return classDesc;
    }
    
    public void setSeaoId(String seaoId)
    {
		this.seaoId = seaoId;
	}

	public void setSeaoDescription(String seaoDescription)
	{
		this.seaoDescription = seaoDescription;
	}

	public void setClassId(String classId)
	{
		this.classId = classId;
	}

	public void setClassDesc(String classDesc)
	{
		this.classDesc = classDesc;
	}
}