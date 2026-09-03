package ca.seao.data_ingester.Utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileUtilities
{
    public static String obtainContentFromFile(String filepath)
    {
        StringBuilder strBuilder = new StringBuilder();
        File file = new File(filepath);
        if (!file.exists())
        {
            return "";
        }

        try (Scanner scanner = new Scanner(file))
        {
            while (scanner.hasNext())
            {
                strBuilder.append(scanner.nextLine());
            }
        }
        catch (FileNotFoundException e)
        {
            return "";
        }

        return strBuilder.toString();
    }
}
