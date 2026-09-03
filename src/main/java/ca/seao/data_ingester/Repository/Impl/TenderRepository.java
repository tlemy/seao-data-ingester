package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Tender;
import ca.seao.data_ingester.Exception.TenderRepositoryException;

@Repository
public class TenderRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public TenderRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public int insert(Tender tender) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlTenderInsert()))
        {
            stmt.setLong(1, tender.getReleaseId());
            stmt.setString(2, tender.getSeaoId());
            stmt.setString(3, tender.getTitle());
            stmt.setString(4, tender.getSeaoStatus());
            stmt.setString(5, tender.getProcurementMethod());
            stmt.setString(6, tender.getProcurementCategory());
            stmt.setDate(7, tender.getStartDate());
            stmt.setInt(8, tender.getNumberTenderers());

            try (ResultSet rs = stmt.executeQuery())
            {
                rs.next();
                return rs.getInt("id");
            }
        }
        catch (SQLException e)
        {
            throw new TenderRepositoryException(e);
        }
    }
}
