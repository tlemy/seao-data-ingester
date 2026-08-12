package ca.octom8.data_ingester.Exception;

public class AwardRepositoryException extends RepositoryException
{
	private static final long serialVersionUID = 1L;

	public AwardRepositoryException(Throwable cause)
	{
		super("AwardRepository", "upsert", cause);
	}
}