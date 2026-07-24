package ca.octom8.data_ingester.Utilities;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ca.octom8.data_ingester.Utilities.FileUtilities;

public class FileUtilitiesTest
{
    private static final String NAME = "src/test/resources/hebdo_20260706_20260712.json";
    
	@Test
	public void whenObtainJsonFromFile_validJsonString()
	{
		String json = FileUtilities.obtainContentFromFile(NAME);
	
		assertTrue(json.startsWith("{"));
		assertTrue(json.endsWith("}"));
	}
}
