package ca.seao.data_ingester.Dao;

public class Role
{
    private long partyId;

    private String tagName;

    public Role(long partyId, String tagName)
    {
        this.partyId = partyId;
        this.tagName = tagName;
    }

    public long getPartyId()
    {
        return partyId;
    }

    public String getTagName()
    {
        return tagName;
    }
}
