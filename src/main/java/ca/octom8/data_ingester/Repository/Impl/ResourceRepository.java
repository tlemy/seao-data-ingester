package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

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

	public Integer insert(Resource resource) throws SQLException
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
	
	public Map<String, String> selectAllResourceNames()
	{
		ApplicationConfig config = ApplicationConfig.getInstance();
		Map<String, String> map = new HashMap<>();
		
		try (PreparedStatement stmt = conn.prepareStatement(config.getSqlResourceSelect())) // TODO: change to select resource names
		{
			try (ResultSet rs = stmt.executeQuery())
			{
				while (rs.next())
				{
					map.put(rs.getString("seaofilename"), "");
				}
			}
		}
		catch (SQLException e)
		{
			throw new ResourceRepositoryException(e);
		}
		return map;
	}
}
