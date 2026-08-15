package ca.seao.data_ingester.Config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ApplicationConfigTest
{
    private static final String SEAO_URL = "https://www.donneesquebec.ca";

    private static final String DOWNLOAD_PATH = "/home/tlemy/Downloads/";

    private ApplicationConfig config = ApplicationConfig.getInstance();

    @Test
    public void whenGetDownloadPath_pathNotNull()
    {
        assertEquals(DOWNLOAD_PATH, config.getLoaderDownloadPath());
    }

    @Test
    public void whenGetSeaoUrl_urlNotNull()
    {
        assertTrue(config.getLoaderSeaoUrl().startsWith(SEAO_URL));
    }

    @Test
    public void whenGetReleaseSelectQuery_queryNotNull()
    {
        assertTrue(config.getSqlReleaseSelect().toLowerCase().startsWith("select"));
    }

    @Test
    public void whenGetAllProperties_propertiesLoadedFromFile()
    {
        assertAll(
            () -> assertEquals("https://www.donneesquebec.ca/recherche/dataset/systeme-electronique-dappel-doffres-seao", config.getLoaderSeaoUrl()),
            () -> assertEquals("/home/tlemy/Downloads/", config.getLoaderDownloadPath()),
            () -> assertEquals(0, config.getLoaderLastLoadYear()),
            () -> assertEquals(0, config.getLoaderLastLoadMonth()),
            () -> assertEquals(0, config.getLoaderLastLoadWeek()),
            () -> assertEquals("resource-item", config.getLoaderItemClassName()),
            () -> assertEquals("data-id", config.getLoaderIdAttributeName()),
            () -> assertEquals("data-lien", config.getLoaderUrlAttributeName()),
            () -> assertEquals("data-format", config.getLoaderFormatAttributeName()),
            () -> assertEquals("jdbc:postgresql://localhost:5432/seao", config.getDbUrl()),
            () -> assertEquals("tlemy", config.getDbUser()),
            () -> assertEquals("pass1234", config.getDbPass()),
            () -> assertEquals("INSERT INTO resource (seaoId, seaoFilename, format) VALUES (?, ?, ?);", config.getSqlResourceInsert()),
            () -> assertEquals("SELECT seaofilename FROM resource;", config.getSqlResourceSelect()),
            () -> assertEquals("INSERT INTO release (ocid, seaoId, datePublication) VALUES (?, ?, ?) RETURNING id", config.getSqlReleaseInsert()),
            () -> assertEquals("SELECT ocid FROM release;", config.getSqlReleaseSelect()),
            () -> assertEquals("INSERT INTO tender (releaseId, seaoId, title, seaoStatus, procurementMethod, procurementCategory, startDate, numberTenderers) VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id", config.getSqlTenderInsert()),
            () -> assertEquals("INSERT INTO item (tenderId, seaoId, seaoDescription, classId, classDesc) VALUES (?, ?, ?, ?, ?)", config.getSqlItemInsert()),
            () -> assertEquals("INSERT INTO procuringEntity (tenderId, seaoName, seaoPartyId) VALUES (?, ?, ?)", config.getSqlProcuringEntityInsert()),
            () -> assertEquals("INSERT INTO award (releaseId, seaoId, seaoStatus, startDate, amountCents, totalAmountCents, currency) VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id", config.getSqlAwardInsert()),
            () -> assertEquals("INSERT INTO supplier (awardId, seaoName, seaoId) VALUES (?, ?, ?)", config.getSqlSupplierInsert()),
            () -> assertEquals("INSERT INTO contract (releaseId, awardId, seaoId, endDate, amountCents, currency) VALUES (?, ?, ?, ?, ?, ?)", config.getSqlContractInsert()),
            () -> assertEquals("INSERT INTO party (releaseId, seaoName, seaoId, detail) VALUES (?, ?, ?, ?) RETURNING id", config.getSqlPartyInsert()),
            () -> assertEquals("INSERT INTO address (partyId, street, city, region, postalCode, country) VALUES (?, ?, ?, ?, ?, ?)", config.getSqlAddressInsert()),
            () -> assertEquals("INSERT INTO role (partyId, tagName) VALUES (?, ?)", config.getSqlRoleInsert()),
            () -> assertEquals("INSERT INTO tags (releaseId, tagName) VALUES (?, ?)", config.getSqlTagInsert()),
            () -> assertEquals("INSERT INTO error (resourceId, errorMessage) VALUES (?, ?)", config.getSqlErrorInsert())
        );
    }
}
