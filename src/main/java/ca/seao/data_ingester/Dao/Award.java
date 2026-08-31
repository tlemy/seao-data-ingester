package ca.seao.data_ingester.Dao;

import java.sql.Date;

public class Award
{
    private int releaseId;

    private String seaoId;

    private String seaoStatus;
    
    private Date startDate;

    private Long amount;
    
    private String currency;

    public Award(int releaseId, String seaoId, String seaoStatus, Date startDate, Long amount, String currency)
    {
        this.releaseId = releaseId;
        this.seaoId = seaoId;
        this.seaoStatus = seaoStatus;
        this.startDate = startDate;
        this.amount = amount;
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

    public Long getAmount()
    {
        return amount;
    }

    public String getCurrency()
    {
        return currency;
    }
}
