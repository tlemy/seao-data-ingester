package ca.seao.data_ingester.Dao;

public class Tag
{
    private long releaseId;

    private String tagName;

    public Tag(long releaseId, String tagName)
    {
        this.releaseId = releaseId;
        this.tagName = tagName;
    }

    public long getReleaseId()
    {
        return releaseId;
    }

    public String getTagName()
    {
        return tagName;
    }
}
