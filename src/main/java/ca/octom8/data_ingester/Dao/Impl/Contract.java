package ca.octom8.data_ingester.Dao.Impl;

import java.sql.Date;

import ca.octom8.data_ingester.Dao.Dao;

public class Contract implements Dao
{
    private int releaseId;

    private String awardId;

    private String seaoId;

    private Date endDate;

    private int amountCents;

    private String currency;

    public Contract(int releaseId, String awardId, String seaoId, Date endDate, int amountCents, String currency)
    {
        this.releaseId = releaseId;
        this.awardId = awardId;
        this.seaoId = seaoId;
        this.endDate = endDate;
        this.amountCents = amountCents;
        this.currency = currency;
    }

    public int getReleaseId()
    {
        return releaseId;
    }

    public String getAwardId()
    {
        return awardId;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public Date getEndDate()
    {
        return endDate;
    }

    public int getAmountCents()
    {
        return amountCents;
    }

    public String getCurrency()
    {
        return currency;
    }
}
