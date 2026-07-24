package ca.octom8.data_ingester;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ca.octom8.data_ingester.Loader.Loader;

@SpringBootApplication
public class DataIngesterApplication implements CommandLineRunner
{
	private Loader loader;

	public static void main(String[] args)
	{
		SpringApplication.run(DataIngesterApplication.class, args);
	}

	@Override
	public void run(String... args)
	{
		loader.retriveFileList();
	}
}
