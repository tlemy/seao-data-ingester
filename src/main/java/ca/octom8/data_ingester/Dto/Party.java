package ca.octom8.data_ingester.Dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Party
{
    @JsonProperty("name")
    private String seaoName;

    @JsonProperty("id")
	private String seaoId;

    @JsonProperty("details")
    private Details details;

    @JsonProperty("address")
    private Address address;

    @JsonProperty("roles")
    private List<String> roles;

    public Party()
    {
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public Details getDetails()
    {
        return details;
    }

    public Address getAddress()
    {
        return address;
    }

    public List<String> getRoles()
    {
        return roles;
    }
    
    public void setSeaoName(String seaoName)
    {
		this.seaoName = seaoName;
	}

	public void setSeaoId(String seaoId)
	{
		this.seaoId = seaoId;
	}

	public void setDetail(Details details)
	{
		this.details = details;
	}

	public void setAddress(Address address)
	{
		this.address = address;
	}

	public void setRoles(List<String> roles)
	{
		this.roles = roles;
	}
}