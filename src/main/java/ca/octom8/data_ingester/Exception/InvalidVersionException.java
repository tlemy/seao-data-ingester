package ca.octom8.data_ingester.Exception;

public class InvalidVersionException extends RuntimeException
{
	private static final long serialVersionUID = -5823010953992497781L;
	
	public InvalidVersionException(String message)
	{
		super(message);
	}
}