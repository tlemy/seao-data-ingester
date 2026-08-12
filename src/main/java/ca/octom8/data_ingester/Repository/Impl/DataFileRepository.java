package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import ca.octom8.data_ingester.Dao.Address;
import ca.octom8.data_ingester.Dao.Award;
import ca.octom8.data_ingester.Dao.Contract;
import ca.octom8.data_ingester.Dao.Item;
import ca.octom8.data_ingester.Dao.Party;
import ca.octom8.data_ingester.Dao.ProcuringEntity;
import ca.octom8.data_ingester.Dao.Release;
import ca.octom8.data_ingester.Dao.Role;
import ca.octom8.data_ingester.Dao.Supplier;
import ca.octom8.data_ingester.Dao.Tag;
import ca.octom8.data_ingester.Dao.Tender;
import ca.octom8.data_ingester.Dto.DataFile;

public class DataFileRepository
{
	private Connection conn;
	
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
	
	public DataFileRepository(Connection connection)
	{
		this.conn = connection;
        this.addrRepo = new AddressRepository(connection);
        this.awardRepo = new AwardRepository(connection);
        this.contrRepo = new ContractRepository(connection);
        this.itemRepo = new ItemRepository(connection);
        this.partyRepo = new PartyRepository(connection);
        this.procRepo = new ProcuringEntityRepository(connection);
        this.relRepo = new ReleaseRepository(connection);
        this.roleRepo = new RoleRepository(connection);
        this.supRepo = new SupplierRepository(connection);
        this.tagRepo = new TagRepository(connection);
        this.tenRepo = new TenderRepository(connection);
	}
	
    public void save(DataFile dataFile) throws SQLException
    {
        if (dataFile.getReleases() == null)
        {
            return;
        }

        for (ca.octom8.data_ingester.Dto.Release dtoRelease : dataFile.getReleases())
        {
            try
            {
                conn.setAutoCommit(false);
                saveRelease(dtoRelease);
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

    private void saveRelease(ca.octom8.data_ingester.Dto.Release dtoRelease) throws SQLException
    {
        int releaseId = relRepo.upsert(new Release(
            dtoRelease.getOcid(),
            dtoRelease.getSeaoId(),
            dtoRelease.getDatePublication()
        ));

        saveTender(dtoRelease.getTender(), releaseId);
        saveAwards(dtoRelease.getAwards(), releaseId);
        saveContracts(dtoRelease.getContracts(), releaseId);
        saveParties(dtoRelease.getParties(), releaseId);
        saveTags(dtoRelease.getTags(), releaseId);
    }

    private void saveTender(ca.octom8.data_ingester.Dto.Tender dtoTender, int releaseId) throws SQLException
    {
        if (dtoTender == null)
        {
            return;
        }

        Date startDate = dtoTender.getTenderPeriod() != null
            ? dtoTender.getTenderPeriod().getStartDate()
            : null;

        int tenderId = tenRepo.upsert(new Tender(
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
            for (ca.octom8.data_ingester.Dto.Item dtoItem : dtoTender.getItems())
            {
                ca.octom8.data_ingester.Dto.Classification classification = dtoItem.getClassification();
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
            ca.octom8.data_ingester.Dto.ProcuringEntity dtoPE = dtoTender.getProcuringEntity();
            procRepo.insert(new ProcuringEntity(
                tenderId,
                dtoPE.getSeaoName(),
                dtoPE.getSeaoPartyId()
            ));
        }
    }

    private void saveAwards(List<ca.octom8.data_ingester.Dto.Award> dtoAwards, int releaseId) throws SQLException
    {
        if (dtoAwards == null)
        {
            return;
        }

        for (ca.octom8.data_ingester.Dto.Award dtoAward : dtoAwards)
        {
            ca.octom8.data_ingester.Dto.Value value = dtoAward.getValue();
            int amountCents = value != null ? value.getAmount() : 0;
            Integer totalAmountCents = value != null ? value.getTotalAmount() : null;
            String currency = value != null ? value.getCurrency() : null;

            int awardId = awardRepo.upsert(new Award(
                releaseId,
                dtoAward.getSeaoId(),
                dtoAward.getSeaoStatus(),
                dtoAward.getStartDate(),
                amountCents,
                totalAmountCents,
                currency
            ));

            if (dtoAward.getSuppliers() != null)
            {
                for (ca.octom8.data_ingester.Dto.Supplier dtoSupplier : dtoAward.getSuppliers())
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

    private void saveContracts(List<ca.octom8.data_ingester.Dto.Contract> dtoContracts, int releaseId) throws SQLException
    {
        if (dtoContracts == null)
        {
            return;
        }

        for (ca.octom8.data_ingester.Dto.Contract dtoContract : dtoContracts)
        {
            ca.octom8.data_ingester.Dto.Value value = dtoContract.getValue();
            int amountCents = value != null ? value.getAmount() : 0;
            String currency = value != null ? value.getCurrency() : null;

            contrRepo.upsert(new Contract(
                releaseId,
                dtoContract.getAwardId(),
                dtoContract.getSeaoId(),
                dtoContract.getEndDate(),
                amountCents,
                currency
            ));
        }
    }

    private void saveParties(List<ca.octom8.data_ingester.Dto.Party> dtoParties, int releaseId) throws SQLException
    {
        if (dtoParties == null)
        {
            return;
        }

        for (ca.octom8.data_ingester.Dto.Party dtoParty : dtoParties)
        {
            ca.octom8.data_ingester.Dto.Details details = dtoParty.getDetails();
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
                ca.octom8.data_ingester.Dto.Address dtoAddress = dtoParty.getAddress();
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

    private void saveTags(List<String> dtoTags, int releaseId) throws SQLException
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
}
