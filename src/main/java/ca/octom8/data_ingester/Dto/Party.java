package ca.octom8.data_ingester.Dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Party
{
    @JsonProperty("name")
    private String seaoName;

    @JsonProperty("id")
	private String seaoId;

    @JsonProperty("isBuyer")
    private boolean isBuyer;

    @JsonProperty("detail")
    private String detail;

    @JsonProperty("address")
    private Address address;

    @JsonProperty("roles")
    private List<Role> roles;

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

    public boolean isBuyer()
    {
        return isBuyer;
    }

    public String getDetail()
    {
        return detail;
    }

    public Address getAddress()
    {
        return address;
    }

    public List<Role> getRoles()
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

	public void setBuyer(boolean isBuyer)
	{
		this.isBuyer = isBuyer;
	}

	public void setDetail(String detail)
	{
		this.detail = detail;
	}

	public void setAddress(Address address)
	{
		this.address = address;
	}

	public void setRoles(List<Role> roles)
	{
		this.roles = roles;
	}
}