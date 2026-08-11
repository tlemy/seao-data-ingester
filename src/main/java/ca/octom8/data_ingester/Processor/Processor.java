package ca.octom8.data_ingester.Processor;

import java.sql.Connection;

import ca.octom8.data_ingester.Dao.Error;
import ca.octom8.data_ingester.Dao.Resource;
import ca.octom8.data_ingester.Repository.Impl.ErrorRepository;
import ca.octom8.data_ingester.Repository.Impl.ResourceRepository;

public class Processor
{
	private ResourceRepository resRepo;
	
	private ErrorRepository errRepo;
	
	public Processor(Connection conn)
	{
		resRepo = new ResourceRepository(conn);
		errRepo = new ErrorRepository(conn);
	}
	
	public Integer trySaveResource(Resource resource)
	{
		try
		{
			return resRepo.saveResource(new Resource(
				resource.getSeaoId(),
				resource.getName(),
				resource.getFormat()
			));
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	
	protected void trySaveError(int id, Exception exceptionToSave)
	{
		try
		{
			errRepo.insert(new Error(id, exceptionToSave.getMessage()));
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
}
