package ca.seao.data_ingester.Dao;

public class Party
{
    private long releaseId;

    private String seaoName;

    private String seaoId;

    private String detail;

    public Party(long releaseId, String seaoName, String seaoId, String detail)
    {
        this.releaseId = releaseId;
        this.seaoName = seaoName;
        this.seaoId = seaoId;
        this.detail = detail;
    }

    public long getReleaseId()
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
