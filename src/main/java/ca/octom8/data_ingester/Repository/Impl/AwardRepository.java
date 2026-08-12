package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Award;
import ca.octom8.data_ingester.Exception.AwardRepositoryException;

public class AwardRepository
{
    private final Connection conn;

    public AwardRepository(Connection conn)
    {
        this.conn = conn;
    }

    public int upsert(Award award) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlAwardUpsert()))
        {
            stmt.setInt(1, award.getReleaseId());
            stmt.setString(2, award.getSeaoId());
            stmt.setString(3, award.getSeaoStatus());
            stmt.setDate(4, award.getStartDate());
            stmt.setInt(5, award.getAmountCents());

            if (award.getTotalAmountCents() != null)
            {
                stmt.setInt(6, award.getTotalAmountCents());
            }
            else
            {
                stmt.setNull(6, Types.INTEGER);
            }

            stmt.setString(7, award.getCurrency());

            try (ResultSet rs = stmt.executeQuery())
            {
                rs.next();
                return rs.getInt("id");
            }
        }
        catch (SQLException e)
        {
            throw new AwardRepositoryException(e);
        }
    }
}
