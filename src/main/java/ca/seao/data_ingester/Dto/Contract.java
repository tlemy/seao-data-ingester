package ca.seao.data_ingester.Dto;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Contract
{
    @JsonProperty("id")
    private String seaoId;

    @JsonProperty("awardID")
	private String awardId;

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

    public String getAwardId()
    {
        return awardId;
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

	public void setAwardId(String awardId)
	{
		this.awardId = awardId;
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