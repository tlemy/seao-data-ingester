package ca.octom8.data_ingester.Exception;

public class PartyRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public PartyRepositoryException(Throwable cause)
	{
		super("PartyRepository", "insert", cause);
	}
}