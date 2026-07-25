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
import ca.octom8.data_ingester.Dto.DataFile;
import ca.octom8.data_ingester.Loader.Loader;
import ca.octom8.data_ingester.Mapper.DataFileMapper;
import ca.octom8.data_ingester.Model.Resource;
import ca.octom8.data_ingester.Utilities.FileUtilities;

@SpringBootApplication
public class DataIngesterApplication implements CommandLineRunner
{
	private static SeaoClient client = new SeaoClient();
	
	private static ApplicationConfig config = new ApplicationConfig("src/main/resources/application.properties");
	
	private static Loader loader = new Loader(config, client);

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
		
		for (int i = 0; i < loadSize; i++)
		{
			try
			{
				System.out.println(String.format("Loading [%d]", i));
				
				DataFile data = retrieveDataFile(resources.get(i));
				
				if (!config.getVersion().equals(data.getVersion()))
				{
					throw new Exception(String.format("Invalid version: %s", data.getVersion()));
				}
				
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
	
	private DataFile retrieveDataFile(Resource resource)
	{
		try 
		{
			String url = loader.retrieveResourceContentDownloadLink(resource);
			Path path = loader.downloadFileForResource(resource.getName(), url);
			String json = FileUtilities.obtainContentFromFile(path.toString());
			Files.delete(path);
			
			return DataFileMapper.jsonToDataFile(json);
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
}
