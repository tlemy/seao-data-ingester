package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Dao.Resource;
import ca.octom8.data_ingester.Exception.ResourceRepositoryException;

public class ResourceRepository
{	
	private final Connection conn;

	public ResourceRepository(Connection conn)
	{
		this.conn = conn;
	}

	public Integer saveResource(Resource resource) throws SQLException
	{
		ApplicationConfig config = ApplicationConfig.getInstance();
		
		try (PreparedStatement stmt = conn.prepareStatement(config.getSqlResourceInsert(), Statement.RETURN_GENERATED_KEYS))
		{
			stmt.setString(1, resource.getSeaoId());
			stmt.setString(2, resource.getName());
			stmt.setString(3, resource.getFormat());
			stmt.executeUpdate();
			
			try (ResultSet rs = stmt.getGeneratedKeys())
            {
                if (rs.next())
                {
                    return rs.getInt(1);
                }
            }
		}
		catch (SQLException e)
		{
			throw new ResourceRepositoryException(e);
		}
		return null;
	}
}
