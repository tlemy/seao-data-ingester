package ca.octom8.data_ingester.Mapper;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import ca.octom8.data_ingester.Dto.DataFile;

public class DataFileMapper
{
	private static final ObjectMapper mapper = new ObjectMapper();
	
	static {
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
	}
	
	public static DataFile jsonToDataFile(String json)
    {
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		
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
