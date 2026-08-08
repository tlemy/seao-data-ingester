package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Error;

public class ErrorRepository
{
    public void insert(Connection conn, Error error) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlErrorInsert()))
        {
            stmt.setInt(1, error.getResourceId());
            stmt.setString(2, error.getErrorMessage());
            stmt.executeUpdate();
        }
    }
}
