package in.co.rays.project_3.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import in.co.rays.project_3.dto.SupplierDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.util.HibDataSource;

/**
 * Hibernate implementation of Supplier model
 * 
 * @author Shivangi
 */
public class SupplierModelHibImp implements SupplierModelInt {

	public long add(SupplierDTO dto) throws ApplicationException, DuplicateRecordException {

		Session session = HibDataSource.getSession();
		Transaction tx = null;
		long pk = 0;

		try {
			tx = session.beginTransaction();
			session.save(dto);
			pk = dto.getId();
			tx.commit();

		} catch (HibernateException e) {
			e.printStackTrace();
			if (tx != null) {
				tx.rollback();
			}
			throw new ApplicationException("Exception in Supplier Add " + e.getMessage());
		} finally {
			session.close();
		}
		return pk;
	}

	public void delete(SupplierDTO dto) throws ApplicationException {

		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.delete(dto);
			tx.commit();

		} catch (HibernateException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw new ApplicationException("Exception in Supplier Delete " + e.getMessage());
		} finally {
			session.close();
		}
	}

	public void update(SupplierDTO dto) throws ApplicationException, DuplicateRecordException {

		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.update(dto);
			tx.commit();

		} catch (HibernateException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw new ApplicationException("Exception in Supplier Update " + e.getMessage());
		} finally {
			session.close();
		}
	}

	public SupplierDTO findByPK(long pk) throws ApplicationException {

		Session session = HibDataSource.getSession();
		SupplierDTO dto = null;

		try {
			dto = (SupplierDTO) session.get(SupplierDTO.class, pk);
		} catch (HibernateException e) {
			throw new ApplicationException("Exception in getting Supplier by PK");
		} finally {
			session.close();
		}
		return dto;
	}

	public List list() throws ApplicationException {
		return list(0, 0);
	}

	public List list(int pageNo, int pageSize) throws ApplicationException {

		Session session = null;
		List list = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(SupplierDTO.class);

			if (pageSize > 0) {
				criteria.setFirstResult(((pageNo - 1) * pageSize));
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Supplier list");
		} finally {
			session.close();
		}
		return list;
	}

	public List search(SupplierDTO dto) throws ApplicationException {
		return search(dto, 0, 0);
	}

	public List search(SupplierDTO dto, int pageNo, int pageSize) throws ApplicationException {

		Session session = null;
		List list = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(SupplierDTO.class);

			if (dto != null) {

				if (dto.getId() != null) {
					criteria.add(Restrictions.eq("id", dto.getId()));
				}

				if (dto.getSupplierName() != null && dto.getSupplierName().length() > 0) {
					criteria.add(Restrictions.like("supplierName", dto.getSupplierName() + "%"));
				}

				if (dto.getMobileNumber() != null && dto.getMobileNumber().length() > 0) {
					criteria.add(Restrictions.like("mobileNumber", dto.getMobileNumber() + "%"));
				}

				if (dto.getCity() != null && dto.getCity().length() > 0) {
					criteria.add(Restrictions.like("city", dto.getCity() + "%"));
				}

				if (dto.getShippingDate() != null) {
					criteria.add(Restrictions.eq("shippingDate", dto.getShippingDate()));
				}
			}

			if (pageSize > 0) {
				criteria.setFirstResult(((pageNo - 1) * pageSize));
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Supplier search");
		} finally {
			session.close();
		}

		return list;
	}
}
