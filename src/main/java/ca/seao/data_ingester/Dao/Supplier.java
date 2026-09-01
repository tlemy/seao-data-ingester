package ca.seao.data_ingester.Dao;

public class Supplier
{
    private long awardId;

    private String seaoName;

    private String seaoId;

    public Supplier(long awardId, String seaoName, String seaoId)
    {
        this.awardId = awardId;
        this.seaoName = seaoName;
        this.seaoId = seaoId;
    }

    public long getAwardId()
    {
        return awardId;
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoId()
    {
        return seaoId;
    }
}
