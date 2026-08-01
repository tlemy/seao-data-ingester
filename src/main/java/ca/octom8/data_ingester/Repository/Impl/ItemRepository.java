package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Impl.Item;

public class ItemRepository
{
    public void insert(Connection conn, Item item) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlItemInsert()))
        {
            stmt.setInt(1, item.getTenderId());
            stmt.setString(2, item.getSeaoId());
            stmt.setString(3, item.getSeaoDescription());
            stmt.setString(4, item.getClassId());
            stmt.setString(5, item.getClassDesc());
            stmt.executeUpdate();
        }
    }
}
