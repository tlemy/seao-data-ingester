package ca.octom8.data_ingester.Exception;

public class ContractRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public ContractRepositoryException(Throwable cause)
	{
		super("ContractRepository", "upsert", cause);
	}
}