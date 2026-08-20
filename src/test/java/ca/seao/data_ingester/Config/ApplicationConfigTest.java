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
            () -> assertEquals("INSERT INTO resource (seao_id, seao_filename, format) VALUES (?, ?, ?);", config.getSqlResourceInsert()),
            () -> assertEquals("SELECT seao_filename FROM resource;", config.getSqlResourceSelect()),
            () -> assertEquals("INSERT INTO release (ocid, seao_id, date_publication) VALUES (?, ?, ?) RETURNING id", config.getSqlReleaseInsert()),
            () -> assertEquals("SELECT ocid FROM release;", config.getSqlReleaseSelect()),
            () -> assertEquals("INSERT INTO tender (release_id, seao_id, title, seao_status, procurement_method, procurement_category, start_date, number_tenderers) VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id", config.getSqlTenderInsert()),
            () -> assertEquals("INSERT INTO item (tender_id, seao_id, seao_description, class_id, class_desc) VALUES (?, ?, ?, ?, ?)", config.getSqlItemInsert()),
            () -> assertEquals("INSERT INTO procuringEntity (tender_id, seao_name, seao_party_id) VALUES (?, ?, ?)", config.getSqlProcuringEntityInsert()),
            () -> assertEquals("INSERT INTO award (release_id, seao_id, seao_status, start_date, amount_cents, total_amount_cents, currency) VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id", config.getSqlAwardInsert()),
            () -> assertEquals("INSERT INTO supplier (award_id, seao_name, seao_id) VALUES (?, ?, ?)", config.getSqlSupplierInsert()),
            () -> assertEquals("INSERT INTO contract (release_id, award_id, seao_id, end_date, amount_cents, currency) VALUES (?, ?, ?, ?, ?, ?)", config.getSqlContractInsert()),
            () -> assertEquals("INSERT INTO party (release_id, seao_name, seao_id, detail) VALUES (?, ?, ?, ?) RETURNING id", config.getSqlPartyInsert()),
            () -> assertEquals("INSERT INTO address (party_id, street, city, region, postal_code, country) VALUES (?, ?, ?, ?, ?, ?)", config.getSqlAddressInsert()),
            () -> assertEquals("INSERT INTO role (party_id, tag_name) VALUES (?, ?)", config.getSqlRoleInsert()),
            () -> assertEquals("INSERT INTO tags (release_id, tag_name) VALUES (?, ?)", config.getSqlTagInsert()),
            () -> assertEquals("INSERT INTO error (resource_id, error_message) VALUES (?, ?)", config.getSqlErrorInsert())
        );
    }
}
