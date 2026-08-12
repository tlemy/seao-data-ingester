package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Role;
import ca.octom8.data_ingester.Exception.RoleRepositoryException;

public class RoleRepository
{
    private final Connection conn;

    public RoleRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(Role role) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlRoleInsert()))
        {
            stmt.setInt(1, role.getPartyId());
            stmt.setString(2, role.getTagName());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RoleRepositoryException(e);
        }
    }
}
