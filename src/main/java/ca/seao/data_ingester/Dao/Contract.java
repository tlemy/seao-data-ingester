package ca.seao.data_ingester.Dao;

import java.sql.Date;

public class Contract
{
    private long releaseId;

    private String awardSeaoId;

    private String seaoId;

    private Date endDate;

    private Long amountCents;

    private String currency;

    public Contract(long releaseId, String awardSeaoId, String seaoId, Date endDate, Long amountCents, String currency)
    {
        this.releaseId = releaseId;
        this.awardSeaoId = awardSeaoId;
        this.seaoId = seaoId;
        this.endDate = endDate;
        this.amountCents = amountCents;
        this.currency = currency;
    }

    public long getReleaseId()
    {
        return releaseId;
    }

    public String getAwardSeaoId()
    {
        return awardSeaoId;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public Date getEndDate()
    {
        return endDate;
    }

    public Long getAmountCents()
    {
        return amountCents;
    }

    public String getCurrency()
    {
        return currency;
    }
}
