package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Tag;

public class TagRepository
{
    private final Connection conn;

    public TagRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(Tag tag) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlTagInsert()))
        {
            stmt.setInt(1, tag.getReleaseId());
            stmt.setString(2, tag.getTagName());
            stmt.executeUpdate();
        }
    }
}
