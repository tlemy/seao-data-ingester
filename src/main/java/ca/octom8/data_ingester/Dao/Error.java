package ca.octom8.data_ingester.Dao;

public class Error
{
	private int id;
	
	private int resourceId;
	
	private String errorMessage;
	
	public Error(int resourceId, String errorMessage)
	{
		this.resourceId = resourceId;
		this.errorMessage = errorMessage;
	}
	
	public int getId()
	{
		return id;
	}

	public int getResourceId()
	{
		return resourceId;
	}

	public String getErrorMessage()
	{
		return errorMessage;
	}
}
