package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Tag;
import ca.seao.data_ingester.Exception.TagRepositoryException;

@Repository
public class TagRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public TagRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Tag tag) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlTagInsert()))
        {
            stmt.setLong(1, tag.getReleaseId());
            stmt.setString(2, tag.getTagName());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new TagRepositoryException(e);
        }
    }
}
