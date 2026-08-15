package ca.octom8.data_ingester.Config;

import java.io.FileInputStream;
import java.util.Properties;

public class ApplicationConfig
{
    private String loaderSeaoUrl;

    private String loaderDownloadPath;

    private int loaderLastLoadYear;

    private int loaderLastLoadMonth;

    private int loaderLastLoadWeek;

    private String loaderItemClassName;

    private String loaderIdAttributeName;

    private String loaderUrlAttributeName;

    private String loaderFormatAttributeName;
    
    private String dbUrl;

    private String dbUser;

    private String dbPass;

    private String sqlResourceInsert;

    private String sqlReleaseInsert;

    private String sqlTenderInsert;

    private String sqlItemInsert;

    private String sqlProcuringEntityInsert;

    private String sqlAwardInsert;

    private String sqlSupplierInsert;

    private String sqlContractInsert;

    private String sqlPartyInsert;

    private String sqlAddressInsert;

    private String sqlRoleInsert;

    private String sqlTagInsert;

    private String sqlErrorInsert;
    
    private String sqlResourceSelect;

    private String sqlReleaseSelect;
    
    private static ApplicationConfig instance = null;
    
    private ApplicationConfig(String filename)
    {
    	Properties props = new Properties();
    	
    	try (FileInputStream fis = new FileInputStream(filename))
    	{
    		props.load(fis);
    		
    		loaderSeaoUrl = props.getProperty("data.loader.seao-url");
            loaderLastLoadYear = Integer.parseInt(props.getProperty("data.loader.last-load-year", "0"));
            loaderLastLoadMonth = Integer.parseInt(props.getProperty("data.loader.last-load-month", "0"));
            loaderLastLoadWeek = Integer.parseInt(props.getProperty("data.loader.last-load-week", "0"));
    		loaderDownloadPath = props.getProperty("data.loader.download-path");
    		loaderItemClassName = props.getProperty("data.loader.item.class-name");
            loaderIdAttributeName = props.getProperty("data.loader.attribute.id-name");
    		loaderUrlAttributeName = props.getProperty("data.loader.attribute.url-name");
    		loaderFormatAttributeName = props.getProperty("data.loader.attribute.format-name");
            dbUrl = props.getProperty("data.seao.db");
            dbUser = props.getProperty("data.seao.user");
            dbPass = props.getProperty("data.seao.pass");
            sqlResourceInsert = props.getProperty("data.sql.resource.insert");
            sqlReleaseInsert = props.getProperty("data.sql.release.insert");
            sqlReleaseSelect = props.getProperty("data.sql.release.select");
            sqlTenderInsert = props.getProperty("data.sql.tender.insert");
            sqlItemInsert = props.getProperty("data.sql.item.insert");
            sqlProcuringEntityInsert = props.getProperty("data.sql.procuringEntity.insert");
            sqlAwardInsert = props.getProperty("data.sql.award.insert");
            sqlSupplierInsert = props.getProperty("data.sql.supplier.insert");
            sqlContractInsert = props.getProperty("data.sql.contract.insert");
            sqlPartyInsert = props.getProperty("data.sql.party.insert");
            sqlAddressInsert = props.getProperty("data.sql.address.insert");
            sqlRoleInsert = props.getProperty("data.sql.role.insert");
            sqlTagInsert = props.getProperty("data.sql.tag.insert");
            sqlErrorInsert = props.getProperty("data.sql.error.insert");
            sqlResourceSelect = props.getProperty("data.sql.resource.select");
    	}	
    	catch (Exception e)
    	{
    		System.out.println(e.getMessage());
    	}
    }
    
    public static ApplicationConfig getInstance()
    {
    	if (instance == null)
    	{
    		instance = new ApplicationConfig("src/main/resources/application.properties");
    	}
    	return instance;
    }

    public String getLoaderSeaoUrl()
    {
        return loaderSeaoUrl;
    }

    public String getLoaderDownloadPath()
    {
        return loaderDownloadPath;
    }

    public int getLoaderLastLoadYear()
    {
        return loaderLastLoadYear;
    }

    public int getLoaderLastLoadMonth()
    {
        return loaderLastLoadMonth;
    }

    public int getLoaderLastLoadWeek()
    {
        return loaderLastLoadWeek;
    }

    public String getLoaderItemClassName()
    {
        return loaderItemClassName;
    }

    public String getLoaderIdAttributeName()
    {
        return loaderIdAttributeName;
    }

    public String getLoaderUrlAttributeName()
    {
        return loaderUrlAttributeName;
    }

    public String getLoaderFormatAttributeName()
    {
        return loaderFormatAttributeName;
    }

    public String getDbUrl()
    {
        return dbUrl;
    }

    public String getDbUser()
    {
        return dbUser;
    }

    public String getDbPass()
    {
        return dbPass;
	}

    public String getSqlResourceInsert()
    {
        return sqlResourceInsert;
    }

    public String getSqlReleaseInsert()
    {
        return sqlReleaseInsert;
    }

    public String getSqlReleaseSelect()
    {
        return sqlReleaseSelect;
    }

    public String getSqlTenderInsert()
    {
        return sqlTenderInsert;
    }

    public String getSqlItemInsert()
    {
        return sqlItemInsert;
    }

    public String getSqlProcuringEntityInsert()
    {
        return sqlProcuringEntityInsert;
    }

    public String getSqlAwardInsert()
    {
        return sqlAwardInsert;
    }

    public String getSqlSupplierInsert()
    {
        return sqlSupplierInsert;
    }

    public String getSqlContractInsert()
    {
        return sqlContractInsert;
    }

    public String getSqlPartyInsert()
    {
        return sqlPartyInsert;
    }

    public String getSqlAddressInsert()
    {
        return sqlAddressInsert;
    }

    public String getSqlRoleInsert()
    {
        return sqlRoleInsert;
    }

    public String getSqlTagInsert()
    {
        return sqlTagInsert;
    }

    public String getSqlErrorInsert()
    {
        return sqlErrorInsert;
    }
    
    public String getSqlResourceSelect()
    {
    	return sqlResourceSelect;
    }
}
