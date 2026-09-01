package ca.seao.data_ingester.Dao;

import java.sql.Date;

public class Tender
{
    private long releaseId;

    private String seaoId;

    private String title;

    private String seaoStatus;

    private String procurementMethod;

    private String procurementCategory;

    private Date startDate;

    private int numberTenderers;

    public Tender(long releaseId, String seaoId, String title, String seaoStatus, String procurementMethod,
            String procurementCategory, Date startDate, int numberTenderers)
    {
        this.releaseId = releaseId;
        this.seaoId = seaoId;
        this.title = title;
        this.seaoStatus = seaoStatus;
        this.procurementMethod = procurementMethod;
        this.procurementCategory = procurementCategory;
        this.startDate = startDate;
        this.numberTenderers = numberTenderers;
    }

    public long getReleaseId()
    {
        return releaseId;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getTitle()
    {
        return title;
    }

    public String getSeaoStatus()
    {
        return seaoStatus;
    }

    public String getProcurementMethod()
    {
        return procurementMethod;
    }

    public String getProcurementCategory()
    {
        return procurementCategory;
    }

    public Date getStartDate()
    {
        return startDate;
    }

    public int getNumberTenderers()
    {
        return numberTenderers;
    }
}
