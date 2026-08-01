package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.Model.Resource;

public class ResourceRepository
{	
	public void saveResource(Connection conn, Resource resource)
	{
		ApplicationConfig config = ApplicationConfig.getInstance();
		
		try
		{
			PreparedStatement statement = conn.prepareStatement(config.getSqlResourceInsert());
			
			statement.setString(1, resource.getId());
			statement.setString(2, resource.getName());
			statement.setString(3, resource.getFormat());
			statement.execute();
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
}
