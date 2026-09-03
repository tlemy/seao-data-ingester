package ca.seao.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.DataSource.DataSource;
import ca.seao.data_ingester.Dao.Resource;
import ca.seao.data_ingester.Exception.ResourceRepositoryException;

@Repository
public class ResourceRepository
{    
	private final DataSource dataSource;
	private final ApplicationConfig config;

	public ResourceRepository(DataSource dataSource, ApplicationConfig config)
	{
		this.dataSource = dataSource;
		this.config = config;
	}

	public Integer insert(Resource resource) throws SQLException
	{
		Connection conn = dataSource.getConnection();
		try (PreparedStatement stmt = conn.prepareStatement(config.getSqlResourceInsert()))
		{
			stmt.setString(1, resource.getSeaoId());
			stmt.setString(2, resource.getName());
			stmt.setString(3, resource.getFormat());

			try (ResultSet rs = stmt.executeQuery())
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
		Map<String, String> map = new HashMap<>();
		Connection conn = dataSource.getConnection();
		try (PreparedStatement stmt = conn.prepareStatement(config.getSqlResourceSelect())) // TODO: change to select resource names
		{
			try (ResultSet rs = stmt.executeQuery())
			{
				while (rs.next())
				{
					map.put(rs.getString("seao_filename"), "");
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
