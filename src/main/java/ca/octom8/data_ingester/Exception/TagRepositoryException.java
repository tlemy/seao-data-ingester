package ca.octom8.data_ingester.Exception;

public class TagRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public TagRepositoryException(Throwable cause)
	{
		super("TagRepository", "insert", cause);
	}
}