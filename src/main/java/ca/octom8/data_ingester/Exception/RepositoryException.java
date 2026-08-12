package ca.octom8.data_ingester.Exception;

public class RepositoryException extends RuntimeException
{
	private static final long serialVersionUID = 1L;

	protected RepositoryException(String repositoryName, String operation, Throwable cause)
	{
		super(repositoryName + " failed during " + operation, cause);
	}
}