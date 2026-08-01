package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Impl.Tag;

public class TagRepository
{
    public void insert(Connection conn, Tag tag) throws SQLException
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
