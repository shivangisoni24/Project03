package in.co.rays.project_3.test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.project_3.dto.DoctorDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.DoctorModelHibImpl;
import in.co.rays.project_3.model.DoctorModelInt;

public class DoctorModelTest {

	public static DoctorModelInt model = new DoctorModelHibImpl();

	public static void main(String[] args) throws Exception {

//		testadd();
//		testUpdate();
//		testdelete();
		testsearch();
//		testFindByPk();
//		testFindByName();
	}

	private static void testadd() throws ApplicationException, DuplicateRecordException, ParseException {

		DoctorDTO dto = new DoctorDTO();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		dto.setName("Dr. Pranita Gayakwad");
		dto.setDob(sdf.parse("23-12-2002"));
		dto.setMobile("8269650503");
		dto.setExpertise("Orthopedic");

		dto.setCreatedBy("admin");
		dto.setModifiedBy("admin");
		dto.setCreatedDatetime(new Timestamp(new Date().getTime()));
		dto.setModifiedDatetime(new Timestamp(new Date().getTime()));

		model.add(dto);

		System.out.println("Doctor added successfully");
	}

	private static void testUpdate() throws ApplicationException, DuplicateRecordException, ParseException {

		DoctorDTO dto = model.findByPK(1L);
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		dto.setName("Dr. ShaShank Soni");
		dto.setDob(sdf.parse("10-10-1996"));
		dto.setMobile("8269650503");
		dto.setExpertise("Neurologist");

		dto.setModifiedBy("admin");
		dto.setModifiedDatetime(new Timestamp(new Date().getTime()));

		model.update(dto);

		System.out.println("Doctor updated successfully");
	}

	private static void testdelete() throws ApplicationException {

		DoctorDTO dto = new DoctorDTO();
		dto.setId(7L);

		model.delete(dto);

		System.out.println("Doctor deleted successfully");
	}

	private static void testsearch() throws ApplicationException {

		DoctorDTO dto = new DoctorDTO();
		dto.setName("Dr.");

		List list = model.search(dto, 1, 10);

		Iterator<DoctorDTO> it = list.iterator();
		while (it.hasNext()) {
			dto = it.next();
			System.out.println(dto.getName());
			System.out.println(dto.getExpertise());
		}
	}

	private static void testFindByPk() throws ApplicationException {

		DoctorDTO dto = model.findByPK(1L);
		System.out.println(dto.getName());
	}

	private static void testFindByName() throws ApplicationException {

		DoctorDTO dto = model.findByName("Dr. ShaShank Soni");
		System.out.println(dto.getName());
	}
}