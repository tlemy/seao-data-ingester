package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Error;
import ca.seao.data_ingester.Exception.ErrorRepositoryException;

@Repository
public class ErrorRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public ErrorRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Error error) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlErrorInsert()))
        {
            stmt.setLong(1, error.getResourceId());
            stmt.setString(2, error.getErrorMessage());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ErrorRepositoryException(e);
        }
    }
}
