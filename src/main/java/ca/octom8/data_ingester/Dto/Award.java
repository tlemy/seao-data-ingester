package ca.octom8.data_ingester.Dto;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Award
{
    @JsonProperty("id")
    private String seaoId;

    @JsonProperty("status")
	private String seaoStatus;

    @JsonProperty("date")
    private Date startDate;

    @JsonProperty("value")
    private Value value;

    @JsonProperty("suppliers")
    private List<Supplier> suppliers;

    public Award()
    {
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getSeaoStatus()
    {
        return seaoStatus;
    }

    public Date getStartDate()
    {
        return startDate;
    }

    public Value getValue()
    {
    	return value;
    }

    public List<Supplier> getSuppliers()
    {
        return suppliers;
    }
    
    public void setSeaoId(String seaoId)
    {
		this.seaoId = seaoId;
	}

	public void setSeaoStatus(String seaoStatus)
	{
		this.seaoStatus = seaoStatus;
	}

	public void setStartDate(Date startDate)
	{
		this.startDate = startDate;
	}

	public void setValue(Value value)
	{
		this.value = value;
	}

	public void setSuppliers(List<Supplier> suppliers)
	{
		this.suppliers = suppliers;
	}
}