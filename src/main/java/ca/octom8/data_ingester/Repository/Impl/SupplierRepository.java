package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Impl.Supplier;

public class SupplierRepository
{
    public void insert(Connection conn, Supplier supplier) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlSupplierInsert()))
        {
            stmt.setInt(1, supplier.getAwardId());
            stmt.setString(2, supplier.getSeaoName());
            stmt.setString(3, supplier.getSeaoId());
            stmt.executeUpdate();
        }
    }
}
