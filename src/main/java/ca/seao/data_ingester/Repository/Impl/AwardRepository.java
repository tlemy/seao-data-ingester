package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Award;
import ca.seao.data_ingester.Exception.AwardRepositoryException;

public class AwardRepository
{
    private final Connection conn;

    public AwardRepository(Connection conn)
    {
        this.conn = conn;
    }

    public int insert(Award award) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlAwardInsert()))
        {
            stmt.setInt(1, award.getReleaseId());
            stmt.setString(2, award.getSeaoId());
            stmt.setString(3, award.getSeaoStatus());
            stmt.setDate(4, award.getStartDate());
            stmt.setLong(5, award.getAmountCents());
            stmt.setString(6, award.getCurrency());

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
