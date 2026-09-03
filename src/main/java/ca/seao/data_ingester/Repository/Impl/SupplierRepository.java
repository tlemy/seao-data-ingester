package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Supplier;
import ca.seao.data_ingester.Exception.SupplierRepositoryException;

@Repository
public class SupplierRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public SupplierRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Supplier supplier) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlSupplierInsert()))
        {
            stmt.setLong(1, supplier.getAwardId());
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
