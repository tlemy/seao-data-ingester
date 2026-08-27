package ca.seao.data_ingester.Dao;

import java.sql.Date;

public class Award
{
    private int releaseId;

    private String seaoId;

    private String seaoStatus;
    
    private Date startDate;

    private Long amountCents;
    
    private String currency;

    public Award(int releaseId, String seaoId, String seaoStatus, Date startDate, Long amountCents, String currency)
    {
        this.releaseId = releaseId;
        this.seaoId = seaoId;
        this.seaoStatus = seaoStatus;
        this.startDate = startDate;
        this.amountCents = amountCents;
        this.currency = currency;
    }
    
    public int getReleaseId()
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

    public Long getAmountCents()
    {
        return amountCents;
    }

    public String getCurrency()
    {
        return currency;
    }
}
