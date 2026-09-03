package ca.seao.data_ingester.Config;

import java.io.FileInputStream;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ConfigurationProperties
@PropertySource("classpath:application.properties")
public class ApplicationConfig
{
    @Value("${data.loader.seao-url}")
    private String loaderSeaoUrl;

    @Value("${data.loader.download-path}")
    private String loaderDownloadPath;

    @Value("${data.loader.last-load-year:0}")
    private int loaderLastLoadYear;

    @Value("${data.loader.last-load-month:0}")
    private int loaderLastLoadMonth;

    @Value("${data.loader.last-load-week:0}")
    private int loaderLastLoadWeek;

    @Value("${data.loader.item.class-name}")
    private String loaderItemClassName;

    @Value("${data.loader.attribute.id-name}")
    private String loaderIdAttributeName;

    @Value("${data.loader.attribute.url-name}")
    private String loaderUrlAttributeName;

    @Value("${data.loader.attribute.format-name}")
    private String loaderFormatAttributeName;

    @Value("${data.seao.db}")
    private String dbUrl;

    @Value("${data.seao.user}")
    private String dbUser;

    @Value("${data.seao.pass}")
    private String dbPass;

    @Value("${data.sql.resource.insert}")
    private String sqlResourceInsert;

    @Value("${data.sql.release.insert}")
    private String sqlReleaseInsert;

    @Value("${data.sql.tender.insert}")
    private String sqlTenderInsert;

    @Value("${data.sql.item.insert}")
    private String sqlItemInsert;

    @Value("${data.sql.procuringEntity.insert}")
    private String sqlProcuringEntityInsert;

    @Value("${data.sql.award.insert}")
    private String sqlAwardInsert;

    @Value("${data.sql.supplier.insert}")
    private String sqlSupplierInsert;

    @Value("${data.sql.contract.insert}")
    private String sqlContractInsert;

    @Value("${data.sql.party.insert}")
    private String sqlPartyInsert;

    @Value("${data.sql.address.insert}")
    private String sqlAddressInsert;

    @Value("${data.sql.role.insert}")
    private String sqlRoleInsert;

    @Value("${data.sql.tag.insert}")
    private String sqlTagInsert;

    @Value("${data.sql.error.insert}")
    private String sqlErrorInsert;

    @Value("${data.sql.resource.select}")
    private String sqlResourceSelect;

    @Value("${data.sql.release.select}")
    private String sqlReleaseSelect;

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

    public void setLoaderSeaoUrl(String loaderSeaoUrl) { this.loaderSeaoUrl = loaderSeaoUrl; }
    public void setLoaderDownloadPath(String loaderDownloadPath) { this.loaderDownloadPath = loaderDownloadPath; }
    public void setLoaderLastLoadYear(int loaderLastLoadYear) { this.loaderLastLoadYear = loaderLastLoadYear; }
    public void setLoaderLastLoadMonth(int loaderLastLoadMonth) { this.loaderLastLoadMonth = loaderLastLoadMonth; }
    public void setLoaderLastLoadWeek(int loaderLastLoadWeek) { this.loaderLastLoadWeek = loaderLastLoadWeek; }
    public void setLoaderItemClassName(String loaderItemClassName) { this.loaderItemClassName = loaderItemClassName; }
    public void setLoaderIdAttributeName(String loaderIdAttributeName) { this.loaderIdAttributeName = loaderIdAttributeName; }
    public void setLoaderUrlAttributeName(String loaderUrlAttributeName) { this.loaderUrlAttributeName = loaderUrlAttributeName; }
    public void setLoaderFormatAttributeName(String loaderFormatAttributeName) { this.loaderFormatAttributeName = loaderFormatAttributeName; }
    public void setDbUrl(String dbUrl) { this.dbUrl = dbUrl; }
    public void setDbUser(String dbUser) { this.dbUser = dbUser; }
    public void setDbPass(String dbPass) { this.dbPass = dbPass; }
    public void setSqlResourceInsert(String sqlResourceInsert) { this.sqlResourceInsert = sqlResourceInsert; }
    public void setSqlReleaseInsert(String sqlReleaseInsert) { this.sqlReleaseInsert = sqlReleaseInsert; }
    public void setSqlTenderInsert(String sqlTenderInsert) { this.sqlTenderInsert = sqlTenderInsert; }
    public void setSqlItemInsert(String sqlItemInsert) { this.sqlItemInsert = sqlItemInsert; }
    public void setSqlProcuringEntityInsert(String sqlProcuringEntityInsert) { this.sqlProcuringEntityInsert = sqlProcuringEntityInsert; }
    public void setSqlAwardInsert(String sqlAwardInsert) { this.sqlAwardInsert = sqlAwardInsert; }
    public void setSqlSupplierInsert(String sqlSupplierInsert) { this.sqlSupplierInsert = sqlSupplierInsert; }
    public void setSqlContractInsert(String sqlContractInsert) { this.sqlContractInsert = sqlContractInsert; }
    public void setSqlPartyInsert(String sqlPartyInsert) { this.sqlPartyInsert = sqlPartyInsert; }
    public void setSqlAddressInsert(String sqlAddressInsert) { this.sqlAddressInsert = sqlAddressInsert; }
    public void setSqlRoleInsert(String sqlRoleInsert) { this.sqlRoleInsert = sqlRoleInsert; }
    public void setSqlTagInsert(String sqlTagInsert) { this.sqlTagInsert = sqlTagInsert; }
    public void setSqlErrorInsert(String sqlErrorInsert) { this.sqlErrorInsert = sqlErrorInsert; }
    public void setSqlResourceSelect(String sqlResourceSelect) { this.sqlResourceSelect = sqlResourceSelect; }
    public void setSqlReleaseSelect(String sqlReleaseSelect) { this.sqlReleaseSelect = sqlReleaseSelect; }
}
