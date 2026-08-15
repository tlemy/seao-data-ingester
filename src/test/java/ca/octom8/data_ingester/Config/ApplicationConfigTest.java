package ca.octom8.data_ingester.Config;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}
