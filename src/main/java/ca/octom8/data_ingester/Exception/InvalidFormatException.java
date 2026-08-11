package ca.octom8.data_ingester.Exception;

public class InvalidFormatException extends RuntimeException
{
	private static final long serialVersionUID = 3382850034469704108L;
	
	public InvalidFormatException(String message)
	{
		super(message);
	}
}