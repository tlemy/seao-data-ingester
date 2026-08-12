package ca.octom8.data_ingester.Exception;

public class ResourceRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public ResourceRepositoryException(Throwable cause)
	{
		super("ResourceRepository", "saveResource", cause);
	}
}