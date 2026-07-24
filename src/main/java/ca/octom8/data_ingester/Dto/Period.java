package ca.octom8.data_ingester.Dto;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Period
{
	@JsonProperty("endDate")
    private Date endDate;

	public Period(Date endDate)
    {
        this.endDate = endDate;
    }

    public Date getEndDate()
    {
        return endDate;
    }
    
    public void setEndDate(Date endDate)
    {
		this.endDate = endDate;
	}
}