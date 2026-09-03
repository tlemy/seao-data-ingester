package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Contract;
import ca.seao.data_ingester.Exception.ContractRepositoryException;

@Repository
public class ContractRepository
{
    private final Connection conn;
    private final ApplicationConfig config;

    public ContractRepository(Connection conn, ApplicationConfig config)
    {
        this.conn = conn;
        this.config = config;
    }

    public void insert(Contract contract) throws SQLException
    {
        try (PreparedStatement stmt = conn.prepareStatement(config.getSqlContractInsert()))
        {
            stmt.setLong(1, contract.getReleaseId());
            stmt.setString(2, contract.getAwardSeaoId());
            stmt.setString(3, contract.getSeaoId());
            stmt.setDate(4, contract.getEndDate());
            stmt.setLong(5, contract.getAmountCents());
            stmt.setString(6, contract.getCurrency());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ContractRepositoryException(e);
        }
    }
}
