package ca.octom8.data_ingester.Dao.Impl;

import ca.octom8.data_ingester.Dao.Dao;

public class Address implements Dao
{
    private int partyId;

    private String street;

    private String city;
    
    private String region;

    private String postalCode;

    private String country;

    public Address(int partyId, String street, String city, String region, String postalCode, String country)
    {
        this.partyId = partyId;
        this.street = street;
        this.city = city;
        this.region = region;
        this.postalCode = postalCode;
        this.country = country;
    }

    public int getPartyId()
    {
        return partyId;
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
}
