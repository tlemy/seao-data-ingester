package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.ProcuringEntity;
import ca.octom8.data_ingester.Exception.ProcuringEntityRepositoryException;

public class ProcuringEntityRepository
{
    private final Connection conn;

    public ProcuringEntityRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(ProcuringEntity procuringEntity) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlProcuringEntityInsert()))
        {
            stmt.setInt(1, procuringEntity.getTenderId());
            stmt.setString(2, procuringEntity.getSeaoName());
            stmt.setString(3, procuringEntity.getSeaoPartyId());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ProcuringEntityRepositoryException(e);
        }
    }
}
