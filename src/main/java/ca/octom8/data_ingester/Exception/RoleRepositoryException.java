package ca.octom8.data_ingester.Exception;

public class RoleRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public RoleRepositoryException(Throwable cause)
	{
		super("RoleRepository", "insert", cause);
	}
}