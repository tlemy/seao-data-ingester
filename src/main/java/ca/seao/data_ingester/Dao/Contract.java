package ca.seao.data_ingester.Dao;

import java.sql.Date;

public class Contract
{
    private long releaseId;

    private String awardId;

    private String seaoId;

    private Date endDate;

    private Long amountCents;

    private String currency;

    public Contract(long releaseId, String awardId, String seaoId, Date endDate, Long amountCents, String currency)
    {
        this.releaseId = releaseId;
        this.awardId = awardId;
        this.seaoId = seaoId;
        this.endDate = endDate;
        this.amountCents = amountCents;
        this.currency = currency;
    }

    public long getReleaseId()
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

    public Long getAmountCents()
    {
        return amountCents;
    }

    public String getCurrency()
    {
        return currency;
    }
}
