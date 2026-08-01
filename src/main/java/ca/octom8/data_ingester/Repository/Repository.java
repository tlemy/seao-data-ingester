package ca.octom8.data_ingester.Repository;

import java.sql.Connection;

import ca.octom8.data_ingester.Dao.Dao;

public interface Repository 
{
	public int upsert(Connection conn, Dao obj);
	
	public void insert(Connection conn, Dao obj);
}
