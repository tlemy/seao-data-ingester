package ca.octom8.data_ingester.Dao.Impl;

import ca.octom8.data_ingester.Dao.Dao;

public class Party implements Dao
{
    private int releaseId;

    private String seaoName;

    private String seaoId;

    private String detail;

    public Party(int releaseId, String seaoName, String seaoId, String detail)
    {
        this.releaseId = releaseId;
        this.seaoName = seaoName;
        this.seaoId = seaoId;
        this.detail = detail;
    }

    public int getReleaseId()
    {
        return releaseId;
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getDetail()
    {
        return detail;
    }
}
