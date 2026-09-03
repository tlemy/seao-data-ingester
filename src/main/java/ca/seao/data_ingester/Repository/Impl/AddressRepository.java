package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Address;
import ca.seao.data_ingester.Exception.AddressRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class AddressRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public AddressRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(Address address) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
