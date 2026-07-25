package ca.octom8.data_ingester.Dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Tender
{
    @JsonProperty("id")
	private String seaoId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("status")
    private String seaoStatus;

    @JsonProperty("procurementMethod")
    private String procurementMethod;

    @JsonProperty("mainProcurementCategory")
    private String procurementCategory;

    @JsonProperty("tenderPeriod")
    private TenderPeriod tenderPeriod;

    @JsonProperty("numberOfTenderers")
    private int numberTenderers;

    @JsonProperty("items")
    private List<Item> items;

    @JsonProperty("procuringEntity")
    private ProcuringEntity procuringEntity;

    public Tender()
    {
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getTitle()
    {
        return title;
    }

    public String getSeaoStatus()
    {
        return seaoStatus;
    }

    public String getProcurementMethod()
    {
        return procurementMethod;
    }

    public String getProcurementCategory()
    {
        return procurementCategory;
    }

    public TenderPeriod getTenderPeriod()
    {
        return tenderPeriod;
    }

    public int getNumberTenderers()
    {
        return numberTenderers;
    }

    public List<Item> getItems()
    {
        return items;
    }

    public ProcuringEntity getProcuringEntity()
    {
        return procuringEntity;
    }
    
    public void setSeaoId(String seaoId) {
		this.seaoId = seaoId;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setSeaoStatus(String seaoStatus)
	{
		this.seaoStatus = seaoStatus;
	}

	public void setProcurementMethod(String procurementMethod)
	{
		this.procurementMethod = procurementMethod;
	}

	public void setProcurementCategory(String procurementCategory)
	{
		this.procurementCategory = procurementCategory;
	}

	public void setTenderPeriod(TenderPeriod tenderPeriod)
	{
		this.tenderPeriod = tenderPeriod;
	}

	public void setNumberTenderers(int numberTenderers)
	{
		this.numberTenderers = numberTenderers;
	}

	public void setItems(List<Item> items)
	{
		this.items = items;
	}

	public void setProcuringEntity(ProcuringEntity procuringEntity)
	{
		this.procuringEntity = procuringEntity;
	}
}