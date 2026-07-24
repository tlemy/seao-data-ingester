package ca.octom8.data_ingester.Filter;

public class Filter 
{
    public static boolean isYearly(String filename)
    {
        return filename.startsWith("Année");
    }    

    public static boolean isMonthly(String filename)
    {
        return filename.startsWith("mensuel");
    }

    public static boolean isWeekly(String filename)
    {
        return filename.startsWith("hebdo");
    }
}
