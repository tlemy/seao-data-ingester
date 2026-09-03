package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Tag;
import ca.seao.data_ingester.Exception.TagRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class TagRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public TagRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(Tag tag) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
