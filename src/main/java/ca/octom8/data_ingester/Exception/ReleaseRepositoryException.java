package ca.octom8.data_ingester.Exception;

public class ReleaseRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public ReleaseRepositoryException(Throwable cause)
	{
		super("ReleaseRepository", "upsert", cause);
	}
}