package ca.seao.data_ingester.Dao;

public class Item
{
    private long tenderId;

    private String seaoId;

    private String seaoDescription;

    private String classId;

    private String classDesc;

    public Item(long tenderId, String seaoId, String seaoDescription, String classId, String classDesc)
    {
        this.tenderId = tenderId;
        this.seaoId = seaoId;
        this.seaoDescription = seaoDescription;
        this.classId = classId;
        this.classDesc = classDesc;
    }

    public long getTenderId()
    {
        return tenderId;
    }

    public String getSeaoId()
    {
        return seaoId;
    }

    public String getSeaoDescription()
    {
        return seaoDescription;
    }

    public String getClassId()
    {
        return classId;
    }

    public String getClassDesc()
    {
        return classDesc;
    }
}
