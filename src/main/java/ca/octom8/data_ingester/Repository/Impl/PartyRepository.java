package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Party;
import ca.octom8.data_ingester.Exception.PartyRepositoryException;

public class PartyRepository
{
    private final Connection conn;

    public PartyRepository(Connection conn)
    {
        this.conn = conn;
    }

    public int insert(Party party) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlPartyInsert()))
        {
            stmt.setInt(1, party.getReleaseId());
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
