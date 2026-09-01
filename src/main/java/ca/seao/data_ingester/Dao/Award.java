package ca.seao.data_ingester.Dao;

import java.sql.Date;

public class Award
{
    private long releaseId;

    private String seaoId;

    private String seaoStatus;
    
    private Date startDate;

    private Long amount;
    
    private String currency;

    public Award(long releaseId, String seaoId, String seaoStatus, Date startDate, Long amount, String currency)
    {
        this.releaseId = releaseId;
        this.seaoId = seaoId;
        this.seaoStatus = seaoStatus;
        this.startDate = startDate;
        this.amount = amount;
        this.currency = currency;
    }
    
    public long getReleaseId()
    {
        return releaseId;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getSeaoStatus()
    {
        return seaoStatus;
    }

    public Date getStartDate()
    {
        return startDate;
    }

    public Long getAmount()
    {
        return amount;
    }

    public String getCurrency()
    {
        return currency;
    }
}
