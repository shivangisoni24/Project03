package in.co.rays.project_3.test;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.project_3.dto.SupplierDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.SupplierModelHibImp;
import in.co.rays.project_3.model.SupplierModelInt;
// import in.co.rays.project_3.model.SupplierModelJDBCImpl;

public class SupplierModelTest {

	public static SupplierModelInt model = new SupplierModelHibImp();
	// public static SupplierModelInt model = new SupplierModelJDBCImpl();

	public static void main(String[] args) throws Exception {

		// addTest();
		// deleteTest();
		// updateTest();
		// findByPKTest();
		// searchTest();
		 listTest();
	}

	public static void listTest() throws ApplicationException {

		SupplierDTO dto = new SupplierDTO();
		List list = new ArrayList();
		list = model.list(0, 0);

		Iterator it = list.iterator();
		while (it.hasNext()) {
			dto = (SupplierDTO) it.next();
			System.out.print(dto.getId());
			System.out.print("\t" + dto.getSupplierName());
			System.out.print("\t" + dto.getMobileNumber());
			System.out.print("\t" + dto.getCity());
			System.out.print("\t" + dto.getShippingDate());
			System.out.print("\t" + dto.getCreatedBy());
			System.out.print("\t" + dto.getModifiedBy());
			System.out.print("\t" + dto.getCreatedDatetime());
			System.out.println("\t" + dto.getModifiedDatetime());
		}
	}

	public static void searchTest() throws ApplicationException {

		SupplierDTO dto1 = new SupplierDTO();
		dto1.setSupplierName("Ram");
		dto1.setCity("Indore");

		ArrayList<SupplierDTO> list =
				(ArrayList<SupplierDTO>) model.search(dto1, 0, 0);

		for (SupplierDTO dto : list) {
			System.out.print(dto.getId());
			System.out.print("\t" + dto.getSupplierName());
			System.out.print("\t" + dto.getMobileNumber());
			System.out.print("\t" + dto.getCity());
			System.out.println("\t" + dto.getShippingDate());
		}
	}

	public static void findByPKTest() throws ApplicationException {

		SupplierDTO dto = model.findByPK(1L);
		System.out.print(dto.getId());
		System.out.print("\t" + dto.getSupplierName());
		System.out.print("\t" + dto.getMobileNumber());
		System.out.print("\t" + dto.getCity());
		System.out.println("\t" + dto.getShippingDate());
	}

	public static void updateTest()
			throws ApplicationException, DuplicateRecordException {

		SupplierDTO dto = new SupplierDTO();
		dto.setId(1L);
		dto.setSupplierName("Ram Suppliers");
		dto.setMobileNumber("8269650503");
		dto.setCity("Indore");
		dto.setShippingDate(new Date());
		dto.setCreatedBy("admin");
		dto.setModifiedBy("admin");
		dto.setCreatedDatetime(new Timestamp(new Date().getTime()));
		dto.setModifiedDatetime(new Timestamp(new Date().getTime()));

		model.update(dto);
	}

	public static void deleteTest() throws ApplicationException {

		SupplierDTO dto = new SupplierDTO();
		dto.setId(8L);
		model.delete(dto);
	}

	public static void addTest() throws Exception {

		SupplierDTO dto = new SupplierDTO();
		dto.setSupplierName("Raman Traders");
		dto.setMobileNumber("8269650503");
		dto.setCity("Bhopal");
		dto.setShippingDate(new Date());
		dto.setCreatedBy("admin");
		dto.setModifiedBy("admin");
		dto.setCreatedDatetime(new Timestamp(new Date().getTime()));
		dto.setModifiedDatetime(new Timestamp(new Date().getTime()));

		long pk = model.add(dto);
		System.out.println("Supplier added with PK : " + pk);
	}
}
