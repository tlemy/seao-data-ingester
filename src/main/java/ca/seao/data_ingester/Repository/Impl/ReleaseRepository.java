package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Release;
import ca.seao.data_ingester.Exception.ReleaseRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class ReleaseRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public ReleaseRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public int insert(Release release) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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

    public Map<String, String> selectAllReleaseNames()
    {
        Map<String, String> map = new HashMap<>();
        java.sql.Connection conn = dataSource.getConnection();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlReleaseSelect()))
        {
            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    map.put(rs.getString("ocid"), "");
                }
            }
        }
        catch (SQLException e)
        {
            throw new ReleaseRepositoryException(e);
        }
        return map;
    }
}
