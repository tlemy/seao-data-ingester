package ca.seao.data_ingester.Dao;

public class Error
{
	private long resourceId;
	
	private String errorMessage;
	
	public Error(int resourceId, String errorMessage)
	{
		this.resourceId = resourceId;
		this.errorMessage = errorMessage;
	}
	
	public long getResourceId()
	{
		return resourceId;
	}

	public String getErrorMessage()
	{
		return errorMessage;
	}
}
