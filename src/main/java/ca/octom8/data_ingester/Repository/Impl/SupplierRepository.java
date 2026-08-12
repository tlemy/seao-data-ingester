package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Supplier;
import ca.octom8.data_ingester.Exception.SupplierRepositoryException;

public class SupplierRepository
{
    private final Connection conn;

    public SupplierRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(Supplier supplier) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlSupplierInsert()))
        {
            stmt.setInt(1, supplier.getAwardId());
            stmt.setString(2, supplier.getSeaoName());
            stmt.setString(3, supplier.getSeaoId());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new SupplierRepositoryException(e);
        }
    }
}
