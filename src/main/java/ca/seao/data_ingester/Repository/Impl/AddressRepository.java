package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Address;
import ca.seao.data_ingester.Exception.AddressRepositoryException;

@Repository
public class AddressRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public AddressRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Address address) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlAddressInsert()))
        {
            stmt.setLong(1, address.getPartyId());
            stmt.setString(2, address.getStreet());
            stmt.setString(3, address.getCity());
            stmt.setString(4, address.getRegion());
            stmt.setString(5, address.getPostalCode());
            stmt.setString(6, address.getCountry());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new AddressRepositoryException(e);
        }
    }
}
