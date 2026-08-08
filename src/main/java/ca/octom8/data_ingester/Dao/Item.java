package ca.octom8.data_ingester.Dao;

public class Item
{
    private int tenderId;

    private String seaoId;

    private String seaoDescription;

    private String classId;

    private String classDesc;

    public Item(int tenderId, String seaoId, String seaoDescription, String classId, String classDesc)
    {
        this.tenderId = tenderId;
        this.seaoId = seaoId;
        this.seaoDescription = seaoDescription;
        this.classId = classId;
        this.classDesc = classDesc;
    }

    public int getTenderId()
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
