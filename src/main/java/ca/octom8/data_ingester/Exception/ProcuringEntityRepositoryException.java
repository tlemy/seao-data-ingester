package ca.octom8.data_ingester.Exception;

public class ProcuringEntityRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public ProcuringEntityRepositoryException(Throwable cause)
	{
		super("ProcuringEntityRepository", "insert", cause);
	}
}