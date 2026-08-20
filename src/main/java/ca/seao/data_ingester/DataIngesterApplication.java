package ca.seao.data_ingester;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ca.seao.data_ingester.Client.SeaoClient;
import ca.seao.data_ingester.DataSource.DataSource;
import ca.seao.data_ingester.DataSource.DataSourceImpl;
import ca.seao.data_ingester.Dao.Resource;
import ca.seao.data_ingester.Loader.Loader;
import ca.seao.data_ingester.Processor.JsonProcessor_v1_1;

@SpringBootApplication
public class DataIngesterApplication implements CommandLineRunner
{
	private Loader loader;
	
	private DataSource dataSrc;
	
	private JsonProcessor_v1_1 jsonProcessor_v1_1;
	
	public static void main(String[] args)
	{
		SpringApplication.run(DataIngesterApplication.class, args);
	}

	@Override
	public void run(String... args)
	{
		init();
		
		Map<String, String> mappedArgs = mapParams(args);
		
		if (mappedArgs.containsKey("id") && mappedArgs.containsKey("format"))
		{
			String resourceName = String.format("%s.%s", mappedArgs.get("id"), mappedArgs.get("format"));
			Resource resource = new Resource(mappedArgs.get("id"), resourceName, mappedArgs.get("format"));
			loadData(List.of(resource));
		}
		else
		{
			loadData(loader.retrieveFileList());
		}
	}
	
	private Map<String, String> mapParams(String[] args)
	{
		List<String> filteredArgs = List.of(args).stream().filter(a -> a.startsWith("-")).toList();
		Map<String, String> result = new HashMap<>();
		
		for (String arg : filteredArgs)
		{
			String[] values = arg.split("=");
			result.put(values[0].replaceFirst("-", ""), values[1]);
		}
		return result;
	}
	
	private void loadData(List<Resource> resources)
	{
		int initLoadSize = resources.size();
		resources = jsonProcessor_v1_1.filterAlreadyInsertedResources(resources);
		int loadSize = resources.size();
		
		System.out.println(String.format("Resources already processed: %d\nResources to process: %d", initLoadSize - loadSize, loadSize));
		
		for (int i = loadSize - 1; i >= 0 ; i--)
		{
			Resource res = resources.get(i);
			Integer id = jsonProcessor_v1_1.tryInsertResource(res);
			
			downloadResource(res);
			
			System.out.println(String.format("\nLoading [%d]", i));
			
			if (0 == jsonProcessor_v1_1.tryProcessDataFile(res, id))
			{
				System.out.println(String.format("Loaded: %s", res.getName()));
			}
			else
			{
				System.out.println(String.format("Error: %s", res.getName()));
			}
			
			deleteResource(res);
		}
	}
	
	private void init()
	{
		loader = new Loader(new SeaoClient());
		dataSrc = DataSourceImpl.getInstance();
		jsonProcessor_v1_1 = new JsonProcessor_v1_1(dataSrc.getConnection());
	}
	
	private void downloadResource(Resource resource)
	{
		String url = loader.retrieveResourceContentDownloadLink(resource);
		Path path = loader.downloadFileForResource(resource.getName(), url);
		resource.setPath(path);
	}
	
	private void deleteResource(Resource resource)
	{
		try
		{
			Files.delete(resource.getPath());
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}
