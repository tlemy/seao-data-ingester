package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Item;
import ca.seao.data_ingester.Exception.ItemRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class ItemRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public ItemRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(Item item) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
