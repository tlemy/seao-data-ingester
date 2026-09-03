package ca.seao.data_ingester.DataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.context.annotation.Configuration;

import ca.seao.data_ingester.Config.ApplicationConfig;

@Configuration
public class DataSourceImpl implements DataSource
{
	private final Connection conn;
	
	public DataSourceImpl(ApplicationConfig config)
	{
		String url = String.format("%s?user=%s&password=%s&ssl=false", config.getDbUrl(), config.getDbUser(), config.getDbPass());
		
		try 
		{
			this.conn = DriverManager.getConnection(url);
		} 
		catch (SQLException e)
		{
			throw new IllegalStateException("Unable to establish datasource connection", e);
		}
	}
	
	public Connection getConnection()
	{
		return this.conn;
	}
}
