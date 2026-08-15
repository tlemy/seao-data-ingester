package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Release;
import ca.octom8.data_ingester.Exception.ReleaseRepositoryException;

public class ReleaseRepository
{
    private final Connection conn;

    public ReleaseRepository(Connection conn)
    {
        this.conn = conn;
    }

    public int insert(Release release) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlReleaseInsert()))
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
        catch (SQLException e)
        {
            throw new ReleaseRepositoryException(e);
        }
    }
}
