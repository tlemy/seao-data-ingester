package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Address;
import ca.octom8.data_ingester.Exception.AddressRepositoryException;

public class AddressRepository
{
    private final Connection conn;

    public AddressRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(Address address) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlAddressInsert()))
        {
            stmt.setInt(1, address.getPartyId());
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
