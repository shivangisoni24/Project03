package in.co.rays.project_3.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import in.co.rays.project_3.dto.PlacementDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.util.HibDataSource;

/**
 * Hibernate implementation of Placement model
 * 
 * @author Shivangi
 */
public class PlacementModelHibImpl implements PlacementModelInt {

	// ================= ADD =================
	public long add(PlacementDTO dto) 
			throws ApplicationException, DuplicateRecordException {

		PlacementDTO existDto = findByCode(dto.getPlacementCode());
		if (existDto != null) {
			throw new DuplicateRecordException("Placement Code already exists");
		}

		Session session = HibDataSource.getSession();
		Transaction tx = null;
		long pk = 0;

		try {
			tx = session.beginTransaction();
			session.save(dto);
			pk = dto.getId();
			tx.commit();

		} catch (HibernateException e) {
			if (tx != null) tx.rollback();
			throw new ApplicationException("Exception in Placement Add " + e.getMessage());
		} finally {
			session.close();
		}
		return pk;
	}

	// ================= DELETE =================
	public void delete(PlacementDTO dto) throws ApplicationException {

		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.delete(dto);
			tx.commit();

		} catch (HibernateException e) {
			if (tx != null) tx.rollback();
			throw new ApplicationException("Exception in Placement Delete " + e.getMessage());
		} finally {
			session.close();
		}
	}

	// ================= UPDATE =================
	public void update(PlacementDTO dto) 
			throws ApplicationException, DuplicateRecordException {

		PlacementDTO existDto = findByCode(dto.getPlacementCode());

		if (existDto != null && existDto.getId() != dto.getId()) {
			throw new DuplicateRecordException("Placement Code already exists");
		}

		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.update(dto);
			tx.commit();

		} catch (HibernateException e) {
			if (tx != null) tx.rollback();
			throw new ApplicationException("Exception in Placement Update " + e.getMessage());
		} finally {
			session.close();
		}
	}

	// ================= FIND BY PK =================
	public PlacementDTO findByPK(long pk) throws ApplicationException {

		Session session = HibDataSource.getSession();
		PlacementDTO dto = null;

		try {
			dto = (PlacementDTO) session.get(PlacementDTO.class, pk);
		} catch (HibernateException e) {
			throw new ApplicationException("Exception in getting Placement by PK");
		} finally {
			session.close();
		}
		return dto;
	}

	// ================= FIND BY CODE =================
	public PlacementDTO findByCode(String placementCode) 
			throws ApplicationException {

		Session session = null;
		PlacementDTO dto = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(PlacementDTO.class);
			criteria.add(Restrictions.eq("placementCode", placementCode));
			List list = criteria.list();

			if (list.size() > 0) {
				dto = (PlacementDTO) list.get(0);
			}

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in getting Placement by Code");
		} finally {
			session.close();
		}
		return dto;
	}

	// ================= LIST =================
	public List list() throws ApplicationException {
		return list(0, 0);
	}

	public List list(int pageNo, int pageSize) throws ApplicationException {

		Session session = null;
		List list = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(PlacementDTO.class);

			if (pageSize > 0) {
				criteria.setFirstResult((pageNo - 1) * pageSize);
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Placement List");
		} finally {
			session.close();
		}
		return list;
	}

	// ================= SEARCH =================
	public List search(PlacementDTO dto) throws ApplicationException {
		return search(dto, 0, 0);
	}

	public List search(PlacementDTO dto, int pageNo, int pageSize) 
			throws ApplicationException {

		Session session = null;
		List list = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(PlacementDTO.class);

			if (dto != null) {

				if (dto.getId() != null) {
					criteria.add(Restrictions.eq("id", dto.getId()));
				}

				if (dto.getPlacementCode() != null && dto.getPlacementCode().length() > 0) {
					criteria.add(Restrictions.like("placementCode", dto.getPlacementCode() + "%"));
				}

				if (dto.getStudentName() != null && dto.getStudentName().length() > 0) {
					criteria.add(Restrictions.like("studentName", dto.getStudentName() + "%"));
				}

				if (dto.getCompanyName() != null && dto.getCompanyName().length() > 0) {
					criteria.add(Restrictions.like("companyName", dto.getCompanyName() + "%"));
				}

				if (dto.getPlacementStatus() != null && dto.getPlacementStatus().length() > 0) {
					criteria.add(Restrictions.like("placementStatus", dto.getPlacementStatus() + "%"));
				}
			}

			if (pageSize > 0) {
				criteria.setFirstResult((pageNo - 1) * pageSize);
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Placement Search");
		} finally {
			session.close();
		}
		return list;
	}
}