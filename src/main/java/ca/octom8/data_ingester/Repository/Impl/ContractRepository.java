package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Contract;
import ca.octom8.data_ingester.Exception.ContractRepositoryException;

public class ContractRepository
{
    private final Connection conn;

    public ContractRepository(Connection conn)
    {
        this.conn = conn;
    }

    public void insert(Contract contract) throws SQLException
    {
        ApplicationConfig config = ApplicationConfig.getInstance();

        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlContractInsert()))
        {
            stmt.setInt(1, contract.getReleaseId());
            stmt.setString(2, contract.getAwardId());
            stmt.setString(3, contract.getSeaoId());
            stmt.setDate(4, contract.getEndDate());
            stmt.setInt(5, contract.getAmountCents());
            stmt.setString(6, contract.getCurrency());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ContractRepositoryException(e);
        }
    }
}
