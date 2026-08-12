package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Error;
import ca.octom8.data_ingester.Exception.ErrorRepositoryException;

public class ErrorRepository
{
    private final Connection conn;

    public ErrorRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(Error error) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlErrorInsert()))
        {
            stmt.setInt(1, error.getResourceId());
            stmt.setString(2, error.getErrorMessage());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ErrorRepositoryException(e);
        }
    }
}
