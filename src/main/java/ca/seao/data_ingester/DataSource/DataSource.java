package ca.seao.data_ingester.DataSource;

import java.sql.Connection;

public interface DataSource 
{
	public Connection getConnection();
}
