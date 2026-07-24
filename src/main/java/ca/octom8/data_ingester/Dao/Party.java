package ca.octom8.data_ingester.Dao;

public class Party
{
    private int releaseId;

    private String seaoName;

    private String seaoId;

    private boolean isBuyer;

    private String detail;

    public Party(int releaseId, String seaoName, String seaoId, boolean isBuyer, String detail)
    {
        this.releaseId = releaseId;
        this.seaoName = seaoName;
        this.seaoId = seaoId;
        this.isBuyer = isBuyer;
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

    public boolean isBuyer()
    {
        return isBuyer;
    }

    public String getDetail()
    {
        return detail;
    }
}
