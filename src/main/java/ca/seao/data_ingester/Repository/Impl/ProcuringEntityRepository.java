package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.ProcuringEntity;
import ca.seao.data_ingester.Exception.ProcuringEntityRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class ProcuringEntityRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public ProcuringEntityRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(ProcuringEntity procuringEntity) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
