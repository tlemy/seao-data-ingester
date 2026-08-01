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
import ca.octom8.data_ingester.Dto.DataFile;
import ca.octom8.data_ingester.Loader.Loader;
import ca.octom8.data_ingester.Mapper.DataFileMapper;
import ca.octom8.data_ingester.Model.Resource;
import ca.octom8.data_ingester.Repository.Impl.DataFileRepository;
import ca.octom8.data_ingester.Repository.Impl.ResourceRepository;
import ca.octom8.data_ingester.Utilities.FileUtilities;

@SpringBootApplication
public class DataIngesterApplication implements CommandLineRunner
{
	private static SeaoClient client = new SeaoClient();
	
	private static Loader loader = new Loader(client);

	public static void main(String[] args)
	{
		SpringApplication.run(DataIngesterApplication.class, args);
	}

	@Override
	public void run(String... args)
	{
		ApplicationConfig config = ApplicationConfig.getInstance();
		DataSource dataSrc = DataSourceImpl.getInstance();
		
		DataFileRepository dataRepo = new DataFileRepository(dataSrc.getConnection());
		ResourceRepository resRepo = new ResourceRepository();
		
		List<Resource> resources = loader.retriveFileList();
		int loadSize = resources.size();
		int success = 0;
		int failure = 0;
		
		for (int i = loadSize - 1; i >= 0 ; i--)
		{
			try
			{
				System.out.println(String.format("Loading [%d]", i));
				
				DataFile data = mapDataFile(resources.get(i));
				
				if (!config.getVersion().equals(data.getVersion()))
				{
					throw new Exception(String.format("Invalid version: %s", data.getVersion()));
				}
				
				resRepo.saveResource(dataSrc.getConnection(), resources.get(i));
				dataRepo.save(data);
				
				System.out.println(String.format("Loaded: %s", resources.get(i).getName()));
				success += 1;
			}
			catch (Exception e)
			{
				System.out.println(e.getMessage());
				failure += 1;
				continue;
			}
		}
		System.out.println(String.format("Success: %d/%d | Failures: %d / %d", success, failure, loadSize));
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
