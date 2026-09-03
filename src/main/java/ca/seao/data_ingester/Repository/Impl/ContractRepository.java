package ca.seao.data_ingester.Repository.Impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Contract;
import ca.seao.data_ingester.Exception.ContractRepositoryException;
import ca.seao.data_ingester.DataSource.DataSource;

@Repository
public class ContractRepository
{
    private final DataSource dataSource;
    private final ApplicationConfig config;

    public ContractRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.config = config;
    }

    public void insert(Contract contract) throws SQLException
    {
        java.sql.Connection conn = dataSource.getConnection();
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
