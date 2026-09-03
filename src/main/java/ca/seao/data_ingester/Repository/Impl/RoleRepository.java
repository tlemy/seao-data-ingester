package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Role;
import ca.seao.data_ingester.Exception.RoleRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class RoleRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public RoleRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(Role role) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
