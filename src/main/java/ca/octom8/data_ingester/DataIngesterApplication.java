package ca.octom8.data_ingester;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ca.octom8.data_ingester.Client.SeaoClient;
import ca.octom8.data_ingester.Config.ApplicationConfig;
import ca.octom8.data_ingester.DataSource.DataSource;
import ca.octom8.data_ingester.DataSource.DataSourceImpl;
import ca.octom8.data_ingester.Dao.Error;
import ca.octom8.data_ingester.Dao.Resource;
import ca.octom8.data_ingester.Dto.DataFile;
import ca.octom8.data_ingester.Exception.InvalidVersionException;
import ca.octom8.data_ingester.Loader.Loader;
import ca.octom8.data_ingester.Mapper.DataFileMapper;
import ca.octom8.data_ingester.Repository.Impl.DataFileRepository;
import ca.octom8.data_ingester.Repository.Impl.ErrorRepository;
import ca.octom8.data_ingester.Repository.Impl.ResourceRepository;
import ca.octom8.data_ingester.Utilities.FileUtilities;

@SpringBootApplication
public class DataIngesterApplication implements CommandLineRunner
{
	private static SeaoClient client = new SeaoClient();
	
	private static Loader loader = new Loader(client);
	
	private ApplicationConfig config = ApplicationConfig.getInstance();
	
	private DataSource dataSrc = DataSourceImpl.getInstance();
	
	private DataFileRepository dataRepo = new DataFileRepository(dataSrc.getConnection());
	
	private ResourceRepository resRepo = new ResourceRepository(dataSrc.getConnection());
	
	private ErrorRepository errRepo = new ErrorRepository(dataSrc.getConnection());

	public static void main(String[] args)
	{
		SpringApplication.run(DataIngesterApplication.class, args);
	}

	@Override
	public void run(String... args)
	{
		List<Resource> resources = loader.retriveFileList();
		int loadSize = resources.size();
		int success = 0;
		int failure = 0;
		int skipped = 0;
		
		for (int i = loadSize - 1; i >= 0 ; i--)
		{
			Integer id = trySaveResource(resources.get(i));
			
			if (id == null)
			{
				System.out.println(String.format("Skipped resource: %s", resources.get(i).getName()));
				skipped += 1;
				continue;
			}
			
			try
			{
				System.out.println(String.format("Loading [%d]", i));
				processDataFile(resources.get(i), config.getVersion());
				System.out.println(String.format("Loaded: %s", resources.get(i).getName()));
				
				success += 1;
			}
			catch (Exception e)
			{
				trySaveError(id, e);
				failure += 1;
				continue;
			}
		}
		System.out.println(String.format("Success: %d | Failures: %d | Skipped: %d | Total: %d", success, failure, skipped, loadSize));
	}
	
	private Integer trySaveResource(Resource resource)
	{
		try
		{
			return resRepo.saveResource(new Resource(
				resource.getId(),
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
	
	private void trySaveError(int id, Exception exceptionToSave)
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
	
	private void processDataFile(Resource resource, String version) throws InvalidVersionException
	{
		DataFile data = mapDataFile(resource);
		
		if (version.equals(data.getVersion()))
		{
			throw new InvalidVersionException(String.format("Version %s is not supported", data.getVersion()));
		}
		
		dataRepo.save(data);
	}
	
	private DataFile mapDataFile(Resource resource)
	{
		DataFileMapper mapper = DataFileMapper.getInstance();
		
		try 
		{
			String url = loader.retrieveResourceContentDownloadLink(resource);
			Path path = loader.downloadFileForResource(resource.getName(), url);
			String json = FileUtilities.obtainContentFromFile(path.toString());
			Files.delete(path);
			
			return mapper.jsonToDataFile(json);
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
}
