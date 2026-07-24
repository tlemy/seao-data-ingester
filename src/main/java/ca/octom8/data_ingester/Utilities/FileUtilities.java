package ca.octom8.data_ingester.Utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileUtilities
{
    public static String obtainContentFromFile(String filepath)
    {
        StringBuilder strBuilder = new StringBuilder();
        File file = new File(filepath);
        Scanner scanner;

        try
        {
            scanner = new Scanner(file);

            while (scanner.hasNext())   
            {
                strBuilder.append(scanner.nextLine());
            }
        }
        catch (FileNotFoundException e)
        {
            e.printStackTrace();
        }

        return strBuilder.toString();
    }
}
