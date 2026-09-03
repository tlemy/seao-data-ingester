package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Role;
import ca.seao.data_ingester.Exception.RoleRepositoryException;

@Repository
public class RoleRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public RoleRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Role role) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlRoleInsert()))
        {
            stmt.setLong(1, role.getPartyId());
            stmt.setString(2, role.getTagName());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RoleRepositoryException(e);
        }
    }
}
