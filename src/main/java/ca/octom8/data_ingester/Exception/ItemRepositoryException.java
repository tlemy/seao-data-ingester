package ca.octom8.data_ingester.Exception;

public class ItemRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public ItemRepositoryException(Throwable cause)
	{
		super("ItemRepository", "insert", cause);
	}
}