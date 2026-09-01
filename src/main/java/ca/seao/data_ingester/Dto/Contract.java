package ca.seao.data_ingester.Dto;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Contract
{
    @JsonProperty("id")
    private String seaoId;

    @JsonProperty("awardID")
	private String awardSeaoId;

    @JsonProperty("dateSigned")
    private Date endDate;

    @JsonProperty("value")
    private AmountValue value;

    public Contract()
    {
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getAwardSeaoId()
    {
        return awardSeaoId;
    }

    public Date getEndDate()
    {
        return endDate;
    }

    public AmountValue getValue()
    {
    	return this.value;
    }
    
    public void setSeaoId(String seaoId)
    {
		this.seaoId = seaoId;
	}

	public void setAwardSeaoId(String awardSeaoId)
	{
		this.awardSeaoId = awardSeaoId;
	}

	public void setEndDate(Date endDate)
	{
		this.endDate = endDate;
	}

	public void setValue(AmountValue value)
	{
		this.value = value;
	}
}