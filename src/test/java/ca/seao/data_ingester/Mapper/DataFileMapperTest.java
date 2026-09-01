package ca.seao.data_ingester.Mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.sql.Date;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import ca.seao.data_ingester.Dto.Address;
import ca.seao.data_ingester.Dto.Award;
import ca.seao.data_ingester.Dto.Contract;
import ca.seao.data_ingester.Dto.DataFile;
import ca.seao.data_ingester.Dto.Item;
import ca.seao.data_ingester.Dto.Party;
import ca.seao.data_ingester.Dto.Release;
import ca.seao.data_ingester.Dto.Tender;
import ca.seao.data_ingester.Utilities.FileUtilities;

public class DataFileMapperTest
{
	private static String json;
	
	private static DataFile file;
	
	private static Release release;
	
	private static Tender tender;
	
	private static Item item;
	
	private static Party buyer;
	
	private static Party supplier;
	
	private static Address buyerAddress;
	
	private static Address supplierAddress;
	
	private static Award award;
	
	private static Contract contract;
	
	@BeforeAll
	public static void init()
	{
		DataFileMapper mapper = DataFileMapper.getInstance();
		
		json = FileUtilities.obtainContentFromFile("src/test/resources/hebdo_20260706_20260712.json");
		file = mapper.jsonToDataFile(json);
		release = file.getReleases().get(0);
		tender = release.getTender();
		item = tender.getItems().get(0);
		buyer = release.getParties().get(0);
		supplier = release.getParties().get(1);
		buyerAddress = buyer.getAddress();
		supplierAddress = supplier.getAddress();
		award = release.getAwards().get(0);
		contract = release.getContracts().get(0);
	}
	
	@Test
	public void whenJsonToDataFile_validDataFileHeader()
	{
		assertEquals("1.1", file.getVersion());
		assertEquals(3, file.getReleases().size());
	}
	
	@Test
	public void whenJsonToDataFile_validRelease()
	{
		assertEquals("ocds-ec9k95-20026026", release.getOcid());
		assertEquals("20260709121848", release.getSeaoId());
		assertEquals(Date.valueOf("2026-07-09").toString(), release.getDatePublication().toString());
		assertEquals(1, release.getTags().size());
		assertEquals("contract", release.getTags().get(0));
		assertEquals(2, release.getParties().size());
		assertEquals(1, release.getAwards().size());
		assertEquals(1, release.getContracts().size());
	}

	@Test
	public void whenJsonToDataFile_validTender()
	{
		assertEquals("2024-277-9116-CR-GG", tender.getSeaoId());
		assertEquals("SERV. HEB. RI - SANTÉ MENTALE ADULTE - RÉS. LAFLEUR (1 PLACE)", tender.getTitle());
		assertEquals("complete", tender.getSeaoStatus());
		assertEquals("direct", tender.getProcurementMethod());
		assertEquals("services", tender.getProcurementCategory());
		assertEquals(Date.valueOf("2026-07-09").toString(), tender.getTenderPeriod().getStartDate().toString());
		assertEquals(1, tender.getNumberTenderers());
		assertEquals("Centre intégré de santé et de services sociaux de Lanaudière", tender.getProcuringEntity().getSeaoName());
		assertEquals("OP-70189", tender.getProcuringEntity().getSeaoPartyId());
		assertEquals(1, tender.getItems().size());
	}

	@Test
	public void whenJsonToDataFile_validItem()
	{
		assertEquals("S7", item.getSeaoId());
		assertEquals("S7 - Services de santé et services sociaux", item.getSeaoDescription());
		assertEquals("85000000", item.getClassification().getClassId());
		assertEquals("Soins de santé", item.getClassification().getDescription());
	}

	@Test
	public void whenJsonToDataFile_validBuyerParty()
	{
		assertEquals("Centre intégré de santé et de services sociaux de Lanaudière", buyer.getSeaoName());
		assertEquals("OP-70189", buyer.getSeaoId());
		assertEquals("buyer", buyer.getRoles().get(0));
		assertEquals("0", buyer.getDetails().getMunicipal());
		assertEquals(1, buyer.getRoles().size());
		assertEquals("buyer", buyer.getRoles().get(0));
	}

	@Test
	public void whenJsonToDataFile_validBuyerAddress()
	{
		assertEquals("245, rue du Curé-Majeau,", buyerAddress.getStreet());
		assertEquals("Joliette", buyerAddress.getCity());
		assertEquals("QC", buyerAddress.getRegion());
		assertEquals("J6E8S8", buyerAddress.getPostalCode());
		assertEquals("CAN", buyerAddress.getCountry());
	}

	@Test
	public void whenJsonToDataFile_validSupplierParty()
	{
		assertEquals("RESIDENCE LAFLEUR INC.", supplier.getSeaoName());
		assertEquals("FO-1144647022", supplier.getSeaoId());
		assertEquals("supplier", supplier.getRoles().get(0));
		assertEquals("1144647022", supplier.getDetails().getNeq());
		assertEquals(1, supplier.getRoles().size());
		assertEquals("supplier", supplier.getRoles().get(0));
	}

	@Test
	public void whenJsonToDataFile_validSupplierAddress()
	{
		assertEquals("101 ch. du Lac-Lambert,", supplierAddress.getStreet());
		assertEquals("Sainte-Angèle-de-Prémont", supplierAddress.getCity());
		assertEquals("QC", supplierAddress.getRegion());
		assertEquals("J0K1R0", supplierAddress.getPostalCode());
		assertEquals("CAN", supplierAddress.getCountry());
	}

	@Test
	public void whenJsonToDataFile_validAward()
	{
		assertEquals("20049807", award.getSeaoId());
		assertEquals("active", award.getSeaoStatus());
		assertEquals(Date.valueOf("2024-09-18"), award.getStartDate());
		assertEquals("92233720368547758.07", award.getValue().getAmount().toString());
		assertEquals("CAD", award.getValue().getCurrency());
		assertEquals(1, award.getSuppliers().size());
		assertEquals("RESIDENCE LAFLEUR INC.", award.getSuppliers().get(0).getSeaoName());
		assertEquals("FO-1144647022", award.getSuppliers().get(0).getSeaoId());
	}

	@Test
	public void whenJsonToDataFile_validContract()
	{
		assertEquals("20049807", contract.getSeaoId());
		assertEquals("20049807", contract.getAwardSeaoId());
		assertEquals(Date.valueOf("2024-09-18"), contract.getEndDate());
		assertEquals(BigDecimal.valueOf(40967.01), contract.getValue().getAmount());
		assertEquals("CAD", contract.getValue().getCurrency());
	}
}
