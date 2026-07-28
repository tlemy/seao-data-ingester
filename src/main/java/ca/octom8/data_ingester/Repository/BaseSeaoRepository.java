package ca.octom8.data_ingester.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import ca.octom8.data_ingester.Config.ApplicationConfig;

public class BaseSeaoRepository
{	
	private Connection connection;
	
	private static BaseSeaoRepository instance;
	
	private BaseSeaoRepository()
	{
		ApplicationConfig config = ApplicationConfig.getInstance();
		String url = String.format("%s?user=%s&password=%s&ssl=false", config.getDbUrl(), config.getDbUser(), config.getDbPass());
		
		try 
		{
			connection = DriverManager.getConnection(url);
		} 
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static BaseSeaoRepository getInstance()
	{
		if (instance == null)
		{
			instance = new BaseSeaoRepository();
		}
		return instance;
	}
	
	public Connection getConnection()
	{
		return this.connection;
	}
}
