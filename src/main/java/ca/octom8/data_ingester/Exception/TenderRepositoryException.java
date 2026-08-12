package ca.octom8.data_ingester.Exception;

public class TenderRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public TenderRepositoryException(Throwable cause)
	{
		super("TenderRepository", "upsert", cause);
	}
}