package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Item;
import ca.seao.data_ingester.Exception.ItemRepositoryException;

@Repository
public class ItemRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public ItemRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Item item) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlItemInsert()))
        {
            stmt.setLong(1, item.getTenderId());
            stmt.setString(2, item.getSeaoId());
            stmt.setString(3, item.getSeaoDescription());
            stmt.setString(4, item.getClassId());
            stmt.setString(5, item.getClassDesc());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ItemRepositoryException(e);
        }
    }
}
