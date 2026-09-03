package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Error;
import ca.seao.data_ingester.Exception.ErrorRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class ErrorRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public ErrorRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(Error error) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
