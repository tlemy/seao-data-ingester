package ca.octom8.data_ingester.Dao;

public class ProcuringEntity
{
    private int tenderId;

    private String seaoName;

    private String seaoPartyId;

    public ProcuringEntity(int tenderId, String seaoName, String seaoPartyId)
    {
        this.tenderId = tenderId;
        this.seaoName = seaoName;
        this.seaoPartyId = seaoPartyId;
    }

    public int getTenderId()
    {
        return tenderId;
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoPartyId()
    {
        return seaoPartyId;
    }
}
