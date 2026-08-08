package ca.octom8.data_ingester.Dao;

import java.sql.Date;

public class Award
{
    private int releaseId;

    private String seaoId;

    private String seaoStatus;
    
    private Date startDate;

    private int amountCents;
    
    private Integer totalAmountCents;
    
    private String currency;

    public Award(int releaseId, String seaoId, String seaoStatus, Date startDate, int amountCents, Integer totalAmountCents, String currency)
    {
        this.releaseId = releaseId;
        this.seaoId = seaoId;
        this.seaoStatus = seaoStatus;
        this.startDate = startDate;
        this.amountCents = amountCents;
        this.totalAmountCents = totalAmountCents;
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

    public int getAmountCents()
    {
        return amountCents;
    }

    public Integer getTotalAmountCents()
    {
        return totalAmountCents;
    }

    public String getCurrency()
    {
        return currency;
    }
}
