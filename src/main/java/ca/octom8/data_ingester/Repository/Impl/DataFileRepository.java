package ca.octom8.data_ingester.Repository.Impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import ca.octom8.data_ingester.Dao.Impl.Address;
import ca.octom8.data_ingester.Dao.Impl.Award;
import ca.octom8.data_ingester.Dao.Impl.Contract;
import ca.octom8.data_ingester.Dao.Impl.Item;
import ca.octom8.data_ingester.Dao.Impl.Party;
import ca.octom8.data_ingester.Dao.Impl.ProcuringEntity;
import ca.octom8.data_ingester.Dao.Impl.Release;
import ca.octom8.data_ingester.Dao.Impl.Role;
import ca.octom8.data_ingester.Dao.Impl.Supplier;
import ca.octom8.data_ingester.Dao.Impl.Tag;
import ca.octom8.data_ingester.Dao.Impl.Tender;
import ca.octom8.data_ingester.Dto.DataFile;

public class DataFileRepository
{
	private Connection conn;
	
	private AddressRepository addrRepo = new AddressRepository();
	
	private AwardRepository awardRepo = new AwardRepository();
	
	private ContractRepository contrRepo = new ContractRepository();
	
	private ItemRepository itemRepo = new ItemRepository();
	
	private PartyRepository partyRepo = new PartyRepository();
	
	private ProcuringEntityRepository procRepo = new ProcuringEntityRepository();
	
	private ReleaseRepository relRepo = new ReleaseRepository();
	
	private RoleRepository roleRepo = new RoleRepository();
	
	private SupplierRepository supRepo = new SupplierRepository();
	
	private TagRepository tagRepo = new TagRepository();
	
	private TenderRepository tenRepo = new TenderRepository();
	
	public DataFileRepository(Connection connection)
	{
		this.conn = connection;
	}
	
    public void save(DataFile dataFile)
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
                e.printStackTrace();
                try
                {
                    conn.rollback();
                }
                catch (SQLException rollbackEx)
                {
                    rollbackEx.printStackTrace();
                }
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
        int releaseId = relRepo.upsert(conn, new Release(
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

        int tenderId = tenRepo.upsert(conn, new Tender(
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

                itemRepo.insert(conn, new Item(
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
            procRepo.insert(conn, new ProcuringEntity(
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

            int awardId = awardRepo.upsert(conn, new Award(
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
                    supRepo.insert(conn, new Supplier(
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

            contrRepo.upsert(conn, new Contract(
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

            int partyId = partyRepo.insert(conn, new Party(
                releaseId,
                dtoParty.getSeaoName(),
                dtoParty.getSeaoId(),
                detail
            ));

            if (dtoParty.getAddress() != null)
            {
                ca.octom8.data_ingester.Dto.Address dtoAddress = dtoParty.getAddress();
                addrRepo.insert(conn, new Address(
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
                    roleRepo.insert(conn, new Role(partyId, roleName));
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
            tagRepo.insert(conn, new Tag(releaseId, tagName));
        }
    }
}
