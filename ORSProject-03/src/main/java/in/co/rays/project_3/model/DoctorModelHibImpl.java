package in.co.rays.project_3.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import in.co.rays.project_3.dto.DoctorDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.util.HibDataSource;

public class DoctorModelHibImpl implements DoctorModelInt {

	@Override
	public long add(DoctorDTO dto) throws ApplicationException, DuplicateRecordException {

		DoctorDTO existDto = findByName(dto.getName());
		if (existDto != null) {
			throw new DuplicateRecordException("Doctor name already exists");
		}

		Session session = HibDataSource.getSession();
		Transaction tx = null;
		long pk = 0;

		try {
			tx = session.beginTransaction();
			pk = (Long) session.save(dto);
			tx.commit();
		} catch (HibernateException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw new ApplicationException("Exception in Doctor Add " + e.getMessage());
		} finally {
			session.close();
		}
		return pk;
	}

	@Override
	public void delete(DoctorDTO dto) throws ApplicationException {

		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.delete(dto);
			tx.commit();
		} catch (HibernateException e) {
			tx.rollback();
			throw new ApplicationException("Exception in Doctor Delete " + e.getMessage());
		} finally {
			session.close();
		}
	}

	@Override
	public void update(DoctorDTO dto) throws ApplicationException, DuplicateRecordException {

		DoctorDTO existDto = findByName(dto.getName());
		if (existDto != null && existDto.getId() != dto.getId()) {
			throw new DuplicateRecordException("Doctor name already exists");
		}

		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.update(dto);
			tx.commit();
		} catch (HibernateException e) {
			tx.rollback();
			throw new ApplicationException("Exception in Doctor Update " + e.getMessage());
		} finally {
			session.close();
		}
	}

	@Override
	public List list() throws ApplicationException {
		return search(null, 0, 0);
	}

	@Override
	public List search(DoctorDTO dto, int pageNo, int pageSize) throws ApplicationException {

		Session session = null;
		List list = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(DoctorDTO.class);

			if (dto != null) {

				if (dto.getName() != null && dto.getName().length() > 0) {
					criteria.add(Restrictions.like("name", dto.getName() + "%"));
				}

				if (dto.getMobile() != null && dto.getMobile().length() > 0) {
					criteria.add(Restrictions.eq("mobile", dto.getMobile()));
				}

				if (dto.getExpertise() != null && dto.getExpertise().length() > 0) {
					criteria.add(Restrictions.like("expertise", dto.getExpertise() + "%"));
				}
			}

			if (pageSize > 0) {
				pageNo = (pageNo - 1) * pageSize;
				criteria.setFirstResult(pageNo);
				criteria.setMaxResults(pageSize);
			}

			list = criteria.list();

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in Doctor Search");
		} finally {
			session.close();
		}

		return list;
	}

	@Override
	public DoctorDTO findByPK(long pk) throws ApplicationException {

		Session session = null;
		DoctorDTO dto = null;

		try {
			session = HibDataSource.getSession();
			dto = (DoctorDTO) session.get(DoctorDTO.class, pk);
		} catch (HibernateException e) {
			throw new ApplicationException("Exception in getting Doctor by PK");
		} finally {
			session.close();
		}

		return dto;
	}

	@Override
	public DoctorDTO findByName(String name) throws ApplicationException {

		Session session = null;
		DoctorDTO dto = null;

		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(DoctorDTO.class);
			criteria.add(Restrictions.eq("name", name));

			List list = criteria.list();
			if (list.size() > 0) {
				dto = (DoctorDTO) list.get(0);
			}

		} catch (HibernateException e) {
			throw new ApplicationException("Exception in findByName of Doctor");
		} finally {
			session.close();
		}

		return dto;
	}
}