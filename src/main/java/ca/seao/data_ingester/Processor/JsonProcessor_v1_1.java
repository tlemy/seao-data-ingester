package ca.seao.data_ingester.Processor;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;

import org.springframework.stereotype.Component;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Resource;
import ca.seao.data_ingester.DataSource.DataSource;
import ca.seao.data_ingester.Dto.DataFile;
import ca.seao.data_ingester.Exception.InvalidFormatException;
import ca.seao.data_ingester.Exception.InvalidVersionException;
import ca.seao.data_ingester.Mapper.DataFileMapper;
import ca.seao.data_ingester.Repository.Impl.DataFileRepository;
import ca.seao.data_ingester.Utilities.FileUtilities;

@Component
public class JsonProcessor_v1_1 extends Processor
{
	public final String VERSION = "1.1";
	
	public final String FORMAT = "json";
	
	protected final DataFileRepository dataRepo;
	
	public JsonProcessor_v1_1(DataSource dataSource, ApplicationConfig config)
	{
		this(dataSource.getConnection(), config);
	}
	
	public JsonProcessor_v1_1(Connection conn, ApplicationConfig config)
	{
		super(conn, config);
		dataRepo = new DataFileRepository(conn, config);
	}
	
	public int tryProcessDataFile(Resource resource, int resourceId)
	{
		try
		{
			processDataFile(resource);
			return 0;
		}
		catch (Exception e)
		{
			tryInsertError(resourceId, e);
			return -1;
		}
	}
	
	private void processDataFile(Resource resource) throws InvalidVersionException, InvalidFormatException, SQLException
	{
		if (!FORMAT.equals(resource.getFormat()))
		{
			throw new InvalidFormatException(String.format("Format %s is not supported", resource.getFormat()));
		}
		
		DataFile data = mapDataFile(resource.getPath());
		
		if (!VERSION.equals(data.getVersion()))
		{
			throw new InvalidVersionException(String.format("Version %s is not supported", data.getVersion()));
		}
		
		dataRepo.insert(data);
	}
	
	private DataFile mapDataFile(Path path)
	{
		String json = FileUtilities.obtainContentFromFile(path.toString());
		DataFileMapper mapper = DataFileMapper.getInstance();
		
		return mapper.jsonToDataFile(json);
	}
}
