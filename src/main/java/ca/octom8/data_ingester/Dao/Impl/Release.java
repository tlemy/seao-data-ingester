package ca.octom8.data_ingester.Dao.Impl;

import java.sql.Date;

import ca.octom8.data_ingester.Dao.Dao;

public class Release implements Dao
{
    private String ocid;

    private String seaoId;

    private Date datePublication;

    public Release(String ocid, String seaoId, Date datePublication)
    {
        this.ocid = ocid;
        this.seaoId = seaoId;
        this.datePublication = datePublication;
    }

    public String getOcid()
    {
        return ocid;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public Date getDatePublication()
    {
        return datePublication;
    }
}
