package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Tender;
import ca.octom8.data_ingester.Exception.TenderRepositoryException;

public class TenderRepository
{
    private final Connection conn;

    public TenderRepository(Connection conn)
    {
        this.conn = conn;
    }

    public int upsert(Tender tender) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlTenderUpsert()))
        {
            stmt.setInt(1, tender.getReleaseId());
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
