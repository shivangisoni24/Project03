package in.co.rays.project_3.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import in.co.rays.project_3.dto.DriverDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.util.HibDataSource;

public class DriverModelHibImpl implements DriverModelInt {

	public long add(DriverDTO dto) throws ApplicationException, DuplicateRecordException {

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
			throw new ApplicationException("Exception in Driver Add " + e.getMessage());
		} finally {
			session.close();
		}
		return pk;
	}

	public void delete(DriverDTO dto) throws ApplicationException {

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
			throw new ApplicationException("Exception in Driver Delete " + e.getMessage());
		} finally {
			session.close();
		}
	}

	public void update(DriverDTO dto) throws ApplicationException, DuplicateRecordException {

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
			throw new ApplicationException("Exception in Driver Update " + e.getMessage());
		} finally {
			session.close();
		}
	}

	public DriverDTO findByPK(long pk) throws ApplicationException {

		Session session = HibDataSource.getSession();
		DriverDTO dto = null;

		try {
			dto = (DriverDTO) session.get(DriverDTO.class, pk);
		} catch (HibernateException e) {
			throw new ApplicationException("Exception in getting Driver by PK");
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
			Criteria criteria = session.createCriteria(DriverDTO.class);

			if (pageSize > 0) {
				criteria.setFirstResult((pageNo - 1) * pageSize);
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Driver List");
		} finally {
			session.close();
		}
		return list;
	}

	public List search(DriverDTO dto) throws ApplicationException {
		return search(dto, 0, 0);
	}

	public List search(DriverDTO dto, int pageNo, int pageSize) throws ApplicationException {

		Session session = null;
		List list = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(DriverDTO.class);

			if (dto != null) {

				if (dto.getId() != null) {
					criteria.add(Restrictions.eq("id", dto.getId()));
				}

				if (dto.getDriverCode() != null && dto.getDriverCode().length() > 0) {
					criteria.add(Restrictions.like("driverCode", dto.getDriverCode() + "%"));
				}

				if (dto.getDriverName() != null && dto.getDriverName().length() > 0) {
					criteria.add(Restrictions.like("driverName", dto.getDriverName() + "%"));
				}

				if (dto.getMobileNo() != null && dto.getMobileNo().length() > 0) {
					criteria.add(Restrictions.like("mobileNo", dto.getMobileNo() + "%"));
				}

				if (dto.getDriverStatus() != null && dto.getDriverStatus().length() > 0) {
					criteria.add(Restrictions.like("driverStatus", dto.getDriverStatus() + "%"));
				}
			}

			if (pageSize > 0) {
				criteria.setFirstResult((pageNo - 1) * pageSize);
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Driver Search");
		} finally {
			session.close();
		}

		return list;
	}
}