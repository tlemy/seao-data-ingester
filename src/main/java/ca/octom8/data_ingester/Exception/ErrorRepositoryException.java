package ca.octom8.data_ingester.Exception;

public class ErrorRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public ErrorRepositoryException(Throwable cause)
	{
		super("ErrorRepository", "insert", cause);
	}
}