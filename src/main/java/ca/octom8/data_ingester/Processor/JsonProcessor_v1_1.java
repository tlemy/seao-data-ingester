package ca.octom8.data_ingester.Processor;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;

import ca.octom8.data_ingester.Dao.Resource;
import ca.octom8.data_ingester.Dto.DataFile;
import ca.octom8.data_ingester.Exception.InvalidFormatException;
import ca.octom8.data_ingester.Exception.InvalidVersionException;
import ca.octom8.data_ingester.Mapper.DataFileMapper;
import ca.octom8.data_ingester.Repository.Impl.DataFileRepository;
import ca.octom8.data_ingester.Utilities.FileUtilities;

public class JsonProcessor_v1_1 extends Processor
{
	public final String VERSION = "1.1";
	
	public final String FORMAT = "json";
	
	protected DataFileRepository dataRepo;
	
	public JsonProcessor_v1_1(Connection conn)
	{
		super(conn);
		
		dataRepo = new DataFileRepository(conn);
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
