package ca.octom8.data_ingester.Mapper;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import ca.octom8.data_ingester.Dto.DataFile;

public class DataFileMapper
{
	private ObjectMapper mapper;
	
	private static DataFileMapper instance;
	
	private DataFileMapper()
	{
		mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
	}
	
	public static DataFileMapper getInstance()
	{
		if (instance == null)
		{
			instance = new DataFileMapper();
		}
		return instance;
	}
	
	public DataFile jsonToDataFile(String json)
    {
		
		
        try
        {
            return mapper.readValue(json, DataFile.class);
        } 
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
