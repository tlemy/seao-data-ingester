package ca.octom8.data_ingester.Exception;

public class SupplierRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public SupplierRepositoryException(Throwable cause)
	{
		super("SupplierRepository", "insert", cause);
	}
}