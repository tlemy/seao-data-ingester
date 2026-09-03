package ca.seao.data_ingester.Repository.Impl;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Repository;

import ca.seao.data_ingester.DataSource.DataSource;

import ca.seao.data_ingester.Config.ApplicationConfig;
import ca.seao.data_ingester.Dao.Address;
import ca.seao.data_ingester.Dao.Award;
import ca.seao.data_ingester.Dao.Contract;
import ca.seao.data_ingester.Dao.Item;
import ca.seao.data_ingester.Dao.Party;
import ca.seao.data_ingester.Dao.ProcuringEntity;
import ca.seao.data_ingester.Dao.Release;
import ca.seao.data_ingester.Dao.Role;
import ca.seao.data_ingester.Dao.Supplier;
import ca.seao.data_ingester.Dao.Tag;
import ca.seao.data_ingester.Dao.Tender;
import ca.seao.data_ingester.Dto.DataFile;

@Repository
public class DataFileRepository
{
    private final DataSource dataSource;
    
    private AddressRepository addrRepo;
	
    private AwardRepository awardRepo;
	
    private ContractRepository contrRepo;
	
    private ItemRepository itemRepo;
	
    private PartyRepository partyRepo;
	
    private ProcuringEntityRepository procRepo;
	
    private ReleaseRepository relRepo;
	
    private RoleRepository roleRepo;
	
    private SupplierRepository supRepo;
	
    private TagRepository tagRepo;
	
    private TenderRepository tenRepo;
	
    public DataFileRepository(DataSource dataSource, ApplicationConfig config)
    {
        this.dataSource = dataSource;
        this.addrRepo = new AddressRepository(dataSource, config);
        this.awardRepo = new AwardRepository(dataSource, config);
        this.contrRepo = new ContractRepository(dataSource, config);
        this.itemRepo = new ItemRepository(dataSource, config);
        this.partyRepo = new PartyRepository(dataSource, config);
        this.procRepo = new ProcuringEntityRepository(dataSource, config);
        this.relRepo = new ReleaseRepository(dataSource, config);
        this.roleRepo = new RoleRepository(dataSource, config);
        this.supRepo = new SupplierRepository(dataSource, config);
        this.tagRepo = new TagRepository(dataSource, config);
        this.tenRepo = new TenderRepository(dataSource, config);
    }
	
    public void insert(DataFile dataFile) throws SQLException
    {
        if (dataFile.getReleases() == null)
        {
            return;
        }

        List<ca.seao.data_ingester.Dto.Release> releases = dataFile.getReleases();
        
        // int initSize = releases.size();
        // releases = filterAlreadyInsertedReleases(releases);
        // int size = releases.size();
        // System.out.println(String.format("Releases already inserted: %d\nReleases to process: %d", initSize - size, size));
        
        for (ca.seao.data_ingester.Dto.Release dtoRelease : releases)
        {
            java.sql.Connection conn = dataSource.getConnection();
            try
            {
                conn.setAutoCommit(false);
                insertRelease(dtoRelease);
                conn.commit();
            }
            catch (SQLException e)
            {
                try
                {
                    conn.rollback();
                }
                catch (SQLException rollbackEx)
                {
                    rollbackEx.printStackTrace();
                }
                throw e;
            }
            catch (RuntimeException e)
            {
                try
                {
                    conn.rollback();
                }
                catch (SQLException rollbackEx)
                {
                    rollbackEx.printStackTrace();
                }
                throw e;
            }
            finally
            {
                try
                {
                    conn.setAutoCommit(true);
                }
                catch (SQLException e)
                {
                    e.printStackTrace();
                }
            }
        }
    }

    private void insertRelease(ca.seao.data_ingester.Dto.Release dtoRelease) throws SQLException
    {
        int releaseId = relRepo.insert(new Release(
            dtoRelease.getOcid(),
            dtoRelease.getSeaoId(),
            dtoRelease.getDatePublication()
        ));

        insertTender(dtoRelease.getTender(), releaseId);
        insertAwards(dtoRelease.getAwards(), releaseId);
        insertContracts(dtoRelease.getContracts(), releaseId);
        insertParties(dtoRelease.getParties(), releaseId);
        insertTags(dtoRelease.getTags(), releaseId);
    }

    private void insertTender(ca.seao.data_ingester.Dto.Tender dtoTender, int releaseId) throws SQLException
    {
        if (dtoTender == null)
        {
            return;
        }

        Date startDate = dtoTender.getTenderPeriod() != null
            ? dtoTender.getTenderPeriod().getStartDate()
            : null;

        int tenderId = tenRepo.insert(new Tender(
            releaseId,
            dtoTender.getSeaoId(),
            dtoTender.getTitle(),
            dtoTender.getSeaoStatus(),
            dtoTender.getProcurementMethod(),
            dtoTender.getProcurementCategory(),
            startDate,
            dtoTender.getNumberTenderers()
        ));

        if (dtoTender.getItems() != null)
        {
            for (ca.seao.data_ingester.Dto.Item dtoItem : dtoTender.getItems())
            {
                ca.seao.data_ingester.Dto.Classification classification = dtoItem.getClassification();
                String classId = classification != null ? classification.getClassId() : null;
                String classDesc = classification != null ? classification.getDescription() : null;

                itemRepo.insert(new Item(
                    tenderId,
                    dtoItem.getSeaoId(),
                    dtoItem.getSeaoDescription(),
                    classId,
                    classDesc
                ));
            }
        }

        if (dtoTender.getProcuringEntity() != null)
        {
            ca.seao.data_ingester.Dto.ProcuringEntity dtoPE = dtoTender.getProcuringEntity();
            procRepo.insert(new ProcuringEntity(
                tenderId,
                dtoPE.getSeaoName(),
                dtoPE.getSeaoPartyId()
            ));
        }
    }

    private void insertAwards(List<ca.seao.data_ingester.Dto.Award> dtoAwards, int releaseId) throws SQLException
    {
        if (dtoAwards == null)
        {
            return;
        }

        for (ca.seao.data_ingester.Dto.Award dtoAward : dtoAwards)
        {
            ca.seao.data_ingester.Dto.AmountValue value = dtoAward.getValue();
            
            String currency = value != null ? value.getCurrency() : null;
            Long amount = Long.valueOf(0);
            
            if (value != null && value.getAmount() != null)
            {
            	amount = value.getAmount().longValue();
            }
            
            int awardId = awardRepo.insert(new Award(
                releaseId,
                dtoAward.getSeaoId(),
                dtoAward.getSeaoStatus(),
                dtoAward.getStartDate(),
                amount,
                currency
            ));

            if (dtoAward.getSuppliers() != null)
            {
                for (ca.seao.data_ingester.Dto.Supplier dtoSupplier : dtoAward.getSuppliers())
                {
                    supRepo.insert(new Supplier(
                        awardId,
                        dtoSupplier.getSeaoName(),
                        dtoSupplier.getSeaoId()
                    ));
                }
            }
        }
    }

    private void insertContracts(List<ca.seao.data_ingester.Dto.Contract> dtoContracts, int releaseId) throws SQLException
    {
        if (dtoContracts == null)
        {
            return;
        }

        for (ca.seao.data_ingester.Dto.Contract dtoContract : dtoContracts)
        {
            ca.seao.data_ingester.Dto.AmountValue value = dtoContract.getValue();
            
            String currency = value != null ? value.getCurrency() : null;
            Long amount = Long.valueOf(0);
            
            if (value != null && value.getAmount() != null)
            {
            	amount = value.getAmount().longValue();
            }

            contrRepo.insert(new Contract(
                releaseId,
                dtoContract.getAwardSeaoId(),
                dtoContract.getSeaoId(),
                dtoContract.getEndDate(),
                amount,
                currency
            ));
        }
    }

    private void insertParties(List<ca.seao.data_ingester.Dto.Party> dtoParties, int releaseId) throws SQLException
    {
        if (dtoParties == null)
        {
            return;
        }

        for (ca.seao.data_ingester.Dto.Party dtoParty : dtoParties)
        {
            ca.seao.data_ingester.Dto.Details details = dtoParty.getDetails();
            String detail = null;
            if (details != null)
            {
                detail = (details.getNeq() != null && !details.getNeq().isEmpty())
                    ? details.getNeq()
                    : details.getMunicipal();
            }

            int partyId = partyRepo.insert(new Party(
                releaseId,
                dtoParty.getSeaoName(),
                dtoParty.getSeaoId(),
                detail
            ));

            if (dtoParty.getAddress() != null)
            {
                ca.seao.data_ingester.Dto.Address dtoAddress = dtoParty.getAddress();
                addrRepo.insert(new Address(
                    partyId,
                    dtoAddress.getStreet(),
                    dtoAddress.getCity(),
                    dtoAddress.getRegion(),
                    dtoAddress.getPostalCode(),
                    dtoAddress.getCountry()
                ));
            }

            if (dtoParty.getRoles() != null)
            {
                for (String roleName : dtoParty.getRoles())
                {
                    roleRepo.insert(new Role(partyId, roleName));
                }
            }
        }
    }

    private void insertTags(List<String> dtoTags, int releaseId) throws SQLException
    {
        if (dtoTags == null)
        {
            return;
        }

        for (String tagName : dtoTags)
        {
            tagRepo.insert(new Tag(releaseId, tagName));
        }
    }
    
    // public List<ca.seao.data_ingester.Dto.Release> filterAlreadyInsertedReleases(List<ca.seao.data_ingester.Dto.Release> incoming)
	// {
	// 	Map<String, String> processed = relRepo.selectAllReleaseNames();
		
	// 	return incoming.stream()
	// 			.filter(r -> processed.get(r.getOcid()) == null)
	// 			.collect(Collectors.toList());
	// }
}
