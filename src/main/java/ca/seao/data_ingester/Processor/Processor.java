package ca.seao.data_ingester.Processor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.DataSource.DataSource;
import ca.seao.data_ingester.Dao.Error;
import ca.seao.data_ingester.Dao.Resource;
import ca.seao.data_ingester.Repository.Impl.ErrorRepository;
import ca.seao.data_ingester.Repository.Impl.ResourceRepository;

public class Processor
{
	private final ResourceRepository resRepo;
	private final ErrorRepository errRepo;
	
	public Processor(ResourceRepository resRepo, ErrorRepository errRepo)
	{
		this.resRepo = resRepo;
		this.errRepo = errRepo;
	}
	
	public Processor(DataSource dataSource, ApplicationConfig config)
	{
		this(new ResourceRepository(dataSource, config), new ErrorRepository(dataSource, config));
	}
	
	public Integer tryInsertResource(Resource resource)
	{
		try
		{
			return resRepo.insert(new Resource(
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
	
	protected void tryInsertError(int id, Exception exceptionToSave)
	{
		try
		{
			errRepo.insert(new Error(id, buildErrorMessage(exceptionToSave)));
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public List<Resource> filterAlreadyInsertedResources(List<Resource> incoming)
	{
		Map<String, String> processed = resRepo.selectAllResourceNames();
		
		return incoming.stream()
				.filter(r -> processed.get(r.getName()) == null)
				.collect(Collectors.toList());
	}

	private String buildErrorMessage(Exception exceptionToSave)
	{
		String message = exceptionToSave.getMessage();

		if (exceptionToSave.getCause() == null)
		{
			return message;
		}

		String causeLine = firstLine(exceptionToSave.getCause().toString());

		if (message == null || message.isBlank())
		{
			return causeLine;
		}

		return message + " | cause: " + causeLine;
	}

	private String firstLine(String value)
	{
		if (value == null)
		{
			return null;
		}

		int lineBreak = value.indexOf('\n');
		if (lineBreak < 0)
		{
			lineBreak = value.indexOf('\r');
		}

		return lineBreak < 0 ? value : value.substring(0, lineBreak);
	}
}
