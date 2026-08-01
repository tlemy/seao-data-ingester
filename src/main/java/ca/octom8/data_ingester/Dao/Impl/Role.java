package ca.octom8.data_ingester.Dao.Impl;

import ca.octom8.data_ingester.Dao.Dao;

public class Role implements Dao
{
    private int partyId;

    private String tagName;

    public Role(int partyId, String tagName)
    {
        this.partyId = partyId;
        this.tagName = tagName;
    }

    public int getPartyId()
    {
        return partyId;
    }

    public String getTagName()
    {
        return tagName;
    }
}
