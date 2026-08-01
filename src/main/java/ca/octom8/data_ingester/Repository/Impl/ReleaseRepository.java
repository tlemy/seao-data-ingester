package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Impl.Release;

public class ReleaseRepository
{
    public int upsert(Connection conn, Release release) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlReleaseUpsert()))
        {
            stmt.setString(1, release.getOcid());
            stmt.setString(2, release.getSeaoId());
            stmt.setDate(3, release.getDatePublication());

            try (ResultSet rs = stmt.executeQuery())
            {
                rs.next();
                return rs.getInt("id");
            }
        }
    }
}
