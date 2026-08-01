package ca.octom8.data_ingester.Dao.Impl;

import ca.octom8.data_ingester.Dao.Dao;

public class Supplier implements Dao
{
    private int awardId;

    private String seaoName;

    private String seaoId;

    public Supplier(int awardId, String seaoName, String seaoId)
    {
        this.awardId = awardId;
        this.seaoName = seaoName;
        this.seaoId = seaoId;
    }

    public int getAwardId()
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
