package in.co.rays.project_3.test;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.project_3.dto.PlacementDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.PlacementModelHibImpl;
import in.co.rays.project_3.model.PlacementModelInt;

public class PlacementModelTest {

	public static PlacementModelInt model = new PlacementModelHibImpl();

	public static void main(String[] args) throws Exception {

		 //addTest();
		//deleteTest();
		// updateTest();
		// findByPKTest();
		// searchTest();
		listTest();
	}

	// ================= LIST =================
	public static void listTest() throws ApplicationException {

		PlacementDTO dto = new PlacementDTO();
		List list = model.list(0, 0);

		Iterator it = list.iterator();
		while (it.hasNext()) {
			dto = (PlacementDTO) it.next();

			System.out.print(dto.getId());
			System.out.print("\t" + dto.getPlacementCode());
			System.out.print("\t" + dto.getStudentName());
			System.out.print("\t" + dto.getCompanyName());
			System.out.print("\t" + dto.getPlacementStatus());
			System.out.print("\t" + dto.getCreatedBy());
			System.out.print("\t" + dto.getModifiedBy());
			System.out.print("\t" + dto.getCreatedDatetime());
			System.out.println("\t" + dto.getModifiedDatetime());
		}
	}

	// ================= SEARCH =================
	public static void searchTest() throws ApplicationException {

		PlacementDTO dto1 = new PlacementDTO();
		dto1.setStudentName("Shashank");

		ArrayList<PlacementDTO> list =
				(ArrayList<PlacementDTO>) model.search(dto1, 0, 0);

		for (PlacementDTO dto : list) {
			System.out.print(dto.getId());
			System.out.print("\t" + dto.getPlacementCode());
			System.out.print("\t" + dto.getStudentName());
			System.out.print("\t" + dto.getCompanyName());
			System.out.println("\t" + dto.getPlacementStatus());
		}
	}

	// ================= FIND BY PK =================
	public static void findByPKTest() throws ApplicationException {

		PlacementDTO dto = model.findByPK(1L);

		System.out.print(dto.getId());
		System.out.print("\t" + dto.getPlacementCode());
		System.out.print("\t" + dto.getStudentName());
		System.out.print("\t" + dto.getCompanyName());
		System.out.println("\t" + dto.getPlacementStatus());
	}

	// ================= UPDATE =================
	public static void updateTest()
			throws ApplicationException, DuplicateRecordException {

		PlacementDTO dto = new PlacementDTO();
		dto.setId(1L);
		dto.setPlacementCode("PLC001");
		dto.setStudentName("Shashank Soni");
		dto.setCompanyName("TCS");
		dto.setPlacementStatus("Selected");

		dto.setCreatedBy("admin");
		dto.setModifiedBy("admin");
		dto.setCreatedDatetime(new Timestamp(new Date().getTime()));
		dto.setModifiedDatetime(new Timestamp(new Date().getTime()));

		model.update(dto);
		System.out.println("Placement Updated Successfully");
	}

	// ================= DELETE =================
	public static void deleteTest() throws ApplicationException {

		PlacementDTO dto = new PlacementDTO();
		dto.setId(8L);

		model.delete(dto);
		System.out.println("Placement Deleted Successfully");
	}

	// ================= ADD =================
	public static void addTest() throws Exception {

		PlacementDTO dto = new PlacementDTO();

		dto.setPlacementCode("PLC008");
		dto.setStudentName("Raj Joshi");
		dto.setCompanyName("L&T");
		dto.setPlacementStatus("Selected");

		dto.setCreatedBy("admin");
		dto.setModifiedBy("admin");
		dto.setCreatedDatetime(new Timestamp(new Date().getTime()));
		dto.setModifiedDatetime(new Timestamp(new Date().getTime()));

		long pk = model.add(dto);

		System.out.println("Placement added with PK : " + pk);
	}
}