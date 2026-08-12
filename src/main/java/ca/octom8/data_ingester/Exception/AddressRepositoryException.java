package ca.octom8.data_ingester.Exception;

public class AddressRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public AddressRepositoryException(Throwable cause)
	{
		super("AddressRepository", "insert", cause);
	}
}