package ca.octom8.data_ingester.Dto;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Release
{
    @JsonProperty("ocid")
    private String ocid;

    @JsonProperty("id")
	private String seaoId;

    @JsonProperty("date")
    private Date datePublication;

    @JsonProperty("tender")
    private Tender tender;

    @JsonProperty("awards")
    private List<Award> awards;

    @JsonProperty("contracts")
    private List<Contract> contracts;

    @JsonProperty("parties")
    private List<Party> parties;

    @JsonProperty("tag")
    private List<String> tags;

    @JsonProperty("uri")
    private String uri;

    public Release()
    {
    }

    public String getOcid()
    {
        return ocid;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public Date getDatePublication()
    {
        return datePublication;
    }

    public Tender getTender()
    {
        return tender;
    }

    public List<Award> getAwards()
    {
        return awards;
    }

    public List<Contract> getContracts()
    {
        return contracts;
    }

    public List<Party> getParties()
    {
        return parties;
    }

    public List<String> getTags()
    {
        return tags;
    }

    public String getUri()
    {
        return uri;
    }
    
    public void setOcid(String ocid)
    {
		this.ocid = ocid;
	}

	public void setSeaoId(String seaoId)
	{
		this.seaoId = seaoId;
	}

	public void setDatePublication(Date datePublication)
	{
		this.datePublication = datePublication;
	}

	public void setTender(Tender tender)
	{
		this.tender = tender;
	}

	public void setAwards(List<Award> awards)
	{
		this.awards = awards;
	}

	public void setContracts(List<Contract> contracts)
	{
		this.contracts = contracts;
	}

	public void setParties(List<Party> parties)
	{
		this.parties = parties;
	}

    public void setTags(List<String> tags)
	{
		this.tags = tags;
	}

	public void setUri(String uri)
	{
		this.uri = uri;
	}
}
