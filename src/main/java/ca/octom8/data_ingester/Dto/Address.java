package ca.octom8.data_ingester.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Address
{
    @JsonProperty("streetAddress")
    private String street;

    @JsonProperty("locality")
	private String city;

    @JsonProperty("region")
    private String region;

    @JsonProperty("postalCode")
    private String postalCode;

    @JsonProperty("countryName")
    private String country;

    public Address()
    {
    }

    public String getStreet()
    {
        return street;
    }

    public String getCity()
    {
        return city;
    }

    public String getRegion()
    {
        return region;
    }

    public String getPostalCode()
    {
        return postalCode;
    }

    public String getCountry()
    {
        return country;
    }
    
    public void setStreet(String street)
    {
		this.street = street;
	}

	public void setCity(String city)
	{
		this.city = city;
	}

	public void setRegion(String region)
	{
		this.region = region;
	}

	public void setPostalCode(String postalCode)
	{
		this.postalCode = postalCode;
	}

	public void setCountry(String country)
	{
		this.country = country;
	}
}