package ca.octom8.data_ingester.Dto;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TenderPeriod
{
	@JsonProperty("startDate")
    private Date startDate;

	public TenderPeriod()
    {
    }

    public Date getStartDate()
    {
        return startDate;
    }
    
    public void setStartDate(Date startDate)
    {
		this.startDate = startDate;
	}
}