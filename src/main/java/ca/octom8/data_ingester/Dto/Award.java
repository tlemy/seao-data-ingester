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

    @JsonProperty("amount")
    private int amountCents;

    @JsonProperty("totalAmount")
    private int totalAmountCents;

    @JsonProperty("currency")
    private String currency;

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

    public int getAmountCents()
    {
        return amountCents;
    }

    public int getTotalAmountCents()
    {
        return totalAmountCents;
    }

    public String getCurrency()
    {
        return currency;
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

	public void setAmountCents(int amountCents)
	{
		this.amountCents = amountCents;
	}

	public void setTotalAmountCents(int totalAmountCents)
	{
		this.totalAmountCents = totalAmountCents;
	}

	public void setCurrency(String currency)
	{
		this.currency = currency;
	}

	public void setSuppliers(List<Supplier> suppliers)
	{
		this.suppliers = suppliers;
	}
}