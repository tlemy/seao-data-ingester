package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Party;
import ca.seao.data_ingester.Exception.PartyRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class PartyRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public PartyRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public int insert(Party party) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlPartyInsert()))
        {
            stmt.setLong(1, party.getReleaseId());
            stmt.setString(2, party.getSeaoName());
            stmt.setString(3, party.getSeaoId());
            stmt.setString(4, party.getDetail());

            try (ResultSet rs = stmt.executeQuery())
            {
                rs.next();
                return rs.getInt("id");
            }
        }
        catch (SQLException e)
        {
            throw new PartyRepositoryException(e);
        }
    }
}
