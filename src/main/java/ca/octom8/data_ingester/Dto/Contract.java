package ca.octom8.data_ingester.Dto;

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

    @JsonProperty("amount")
    private int amountCents;

    @JsonProperty("currency")
    private String currency;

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

    public int getAmountCents()
    {
        return amountCents;
    }

    public String getCurrency()
    {
        return currency;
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

	public void setAmountCents(int amountCents)
	{
		this.amountCents = amountCents;
	}

	public void setCurrency(String currency)
	{
		this.currency = currency;
	}
}