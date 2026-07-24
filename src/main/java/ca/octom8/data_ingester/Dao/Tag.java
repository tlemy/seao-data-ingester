package ca.octom8.data_ingester.Dao;

public class Tag
{
    private int releaseId;

    private String tagName;

    public Tag(int releaseId, String tagName)
    {
        this.releaseId = releaseId;
        this.tagName = tagName;
    }

    public int getReleaseId()
    {
        return releaseId;
    }

    public String getTagName()
    {
        return tagName;
    }
}
