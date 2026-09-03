package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.ProcuringEntity;
import ca.seao.data_ingester.Exception.ProcuringEntityRepositoryException;

@Repository
public class ProcuringEntityRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public ProcuringEntityRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(ProcuringEntity procuringEntity) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlProcuringEntityInsert()))
        {
            stmt.setLong(1, procuringEntity.getTenderId());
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
