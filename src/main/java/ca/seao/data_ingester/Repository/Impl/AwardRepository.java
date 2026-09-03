package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Award;
import ca.seao.data_ingester.Exception.AwardRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class AwardRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public AwardRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public int insert(Award award) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlAwardInsert()))
        {
            stmt.setLong(1, award.getReleaseId());
            stmt.setString(2, award.getSeaoId());
            stmt.setString(3, award.getSeaoStatus());
            stmt.setDate(4, award.getStartDate());
            stmt.setLong(5, award.getAmount());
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
