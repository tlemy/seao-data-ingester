package ca.seao.data_ingester.Config;

public final class ApplicationConfigTestUtils
{
    private ApplicationConfigTestUtils()
    {
    }

    public static ApplicationConfig buildConfig()
    {
        ApplicationConfig config = new ApplicationConfig();
        config.setLoaderSeaoUrl("https://www.donneesquebec.ca/recherche/dataset/systeme-electronique-dappel-doffres-seao");
        config.setLoaderDownloadPath("/home/tlemy/Downloads/");
        config.setLoaderLastLoadYear(0);
        config.setLoaderLastLoadMonth(0);
        config.setLoaderLastLoadWeek(0);
        config.setLoaderItemClassName("resource-item");
        config.setLoaderIdAttributeName("data-id");
        config.setLoaderUrlAttributeName("data-lien");
        config.setLoaderFormatAttributeName("data-format");
        config.setDbUrl("jdbc:postgresql://localhost:5432/seao");
        config.setDbUser("tlemy");
        config.setDbPass("pass1234");
        config.setSqlResourceInsert("INSERT INTO resource (seao_id, seao_filename, format) VALUES (?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET seao_filename = EXCLUDED.seao_filename, format = EXCLUDED.format RETURNING id");
        config.setSqlResourceSelect("SELECT seao_filename FROM resource;");
        config.setSqlReleaseInsert("INSERT INTO release (ocid, seao_id, date_publication) VALUES (?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET ocid = EXCLUDED.ocid, date_publication = EXCLUDED.date_publication RETURNING id");
        config.setSqlReleaseSelect("SELECT ocid FROM release;");
        config.setSqlTenderInsert("INSERT INTO tender (release_id, seao_id, title, seao_status, procurement_method, procurement_category, start_date, number_tenderers) VALUES (?, ?, ?, ?, ?, ?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET release_id = EXCLUDED.release_id, title = EXCLUDED.title, seao_status = EXCLUDED.seao_status, procurement_method = EXCLUDED.procurement_method, procurement_category = EXCLUDED.procurement_category, start_date = EXCLUDED.start_date, number_tenderers = EXCLUDED.number_tenderers RETURNING id");
        config.setSqlItemInsert("INSERT INTO item (tender_id, seao_id, seao_description, class_id, class_desc) VALUES (?, ?, ?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET tender_id = EXCLUDED.tender_id, seao_description = EXCLUDED.seao_description, class_id = EXCLUDED.class_id, class_desc = EXCLUDED.class_desc");
        config.setSqlProcuringEntityInsert("INSERT INTO procuringEntity (tender_id, seao_name, seao_party_id) VALUES (?, ?, ?)");
        config.setSqlAwardInsert("INSERT INTO award (release_id, seao_id, seao_status, start_date, amount, currency) VALUES (?, ?, ?, ?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET release_id = EXCLUDED.release_id, seao_status = EXCLUDED.seao_status, start_date = EXCLUDED.start_date, amount = EXCLUDED.amount, currency = EXCLUDED.currency RETURNING id");
        config.setSqlSupplierInsert("INSERT INTO supplier (award_id, seao_name, seao_id) VALUES (?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET award_id = EXCLUDED.award_id, seao_name = EXCLUDED.seao_name");
        config.setSqlContractInsert("INSERT INTO contract (release_id, award_seao_id, seao_id, end_date, amount, currency) VALUES (?, ?, ?, ?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET release_id = EXCLUDED.release_id, award_seao_id = EXCLUDED.award_seao_id, end_date = EXCLUDED.end_date, amount = EXCLUDED.amount, currency = EXCLUDED.currency");
        config.setSqlPartyInsert("INSERT INTO party (release_id, seao_name, seao_id, detail) VALUES (?, ?, ?, ?) ON CONFLICT (seao_id) DO UPDATE SET release_id = EXCLUDED.release_id, seao_name = EXCLUDED.seao_name, detail = EXCLUDED.detail RETURNING id");
        config.setSqlAddressInsert("INSERT INTO address (party_id, street, city, region, postal_code, country) VALUES (?, ?, ?, ?, ?, ?)");
        config.setSqlRoleInsert("INSERT INTO role (party_id, tag_name) VALUES (?, ?)");
        config.setSqlTagInsert("INSERT INTO tags (release_id, tag_name) VALUES (?, ?)");
        config.setSqlErrorInsert("INSERT INTO error (resource_id, error_message) VALUES (?, ?)");
        return config;
    }
}
