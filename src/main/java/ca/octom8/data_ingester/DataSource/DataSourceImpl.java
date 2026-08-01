package ca.octom8.data_ingester.DataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;

public class DataSourceImpl implements DataSource
{
	private Connection conn;
	
	private static class LazyLoader
	{
		static final DataSource INSTANCE = new DataSourceImpl();
	}
	
	private DataSourceImpl() throws NullPointerException
	{
		init(ApplicationConfig.getInstance());
	}
	
	private void init(ApplicationConfig config)
	{
		String url = String.format("%s?user=%s&password=%s&ssl=false", config.getDbUrl(), config.getDbUser(), config.getDbPass());
		
		try 
		{
			conn = DriverManager.getConnection(url);
		} 
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static DataSource getInstance()
	{
		return LazyLoader.INSTANCE;
	}
	
	public Connection getConnection()
	{
		return this.conn;
	}
}
