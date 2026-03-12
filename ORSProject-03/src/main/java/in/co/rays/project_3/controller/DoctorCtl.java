package in.co.rays.project_3.controller;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.co.rays.project_3.dto.BaseDTO;
import in.co.rays.project_3.dto.DoctorDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.DoctorModelInt;
import in.co.rays.project_3.model.ModelFactory;
import in.co.rays.project_3.util.DataUtility;
import in.co.rays.project_3.util.DataValidator;
import in.co.rays.project_3.util.PropertyReader;
import in.co.rays.project_3.util.ServletUtility;

@WebServlet(urlPatterns = { "/ctl/DoctorCtl" })
public class DoctorCtl extends BaseCtl {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("name"))) {
			request.setAttribute("name", PropertyReader.getValue("error.require", "name"));
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("dob"))) {
			request.setAttribute("dob", PropertyReader.getValue("error.require", "dob"));
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("mobile"))) {
			request.setAttribute("mobile", PropertyReader.getValue("error.require", "mobile"));
			pass = false;
		}

		if (DataValidator.isNull(request.getParameter("expertise"))) {
			request.setAttribute("expertise", PropertyReader.getValue("error.require", "expertise"));
			pass = false;
		}

		return pass;
	}

	@Override
	protected BaseDTO populateDTO(HttpServletRequest request) {

		DoctorDTO dto = new DoctorDTO();

		dto.setId(DataUtility.getLong(request.getParameter("id")));
		dto.setName(DataUtility.getString(request.getParameter("name")));
		dto.setDob(DataUtility.getDate(request.getParameter("dob")));
		dto.setMobile(DataUtility.getString(request.getParameter("mobile")));
		dto.setExpertise(DataUtility.getString(request.getParameter("expertise")));

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			if (!DataValidator.isNull(request.getParameter("dob"))) {
				dto.setDob(sdf.parse(request.getParameter("dob")));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}

		populateBean(dto, request);

		return dto;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = DataUtility.getString(request.getParameter("operation"));
		long id = DataUtility.getLong(request.getParameter("id"));

		DoctorModelInt model = ModelFactory.getInstance().getDoctorModel();

		if (id > 0 || op != null) {
			DoctorDTO dto;
			try {
				dto = model.findByPK(id);
				ServletUtility.setDto(dto, request);
			} catch (ApplicationException e) {
				ServletUtility.handleDBDown(getView(), request, response);
				return;
			}
		}

		ServletUtility.forward(getView(), request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = DataUtility.getString(request.getParameter("operation"));
		DoctorModelInt model = ModelFactory.getInstance().getDoctorModel();
		long id = DataUtility.getLong(request.getParameter("id"));

		if (OP_SAVE.equalsIgnoreCase(op) || OP_UPDATE.equalsIgnoreCase(op)) {

			DoctorDTO dto = (DoctorDTO) populateDTO(request);

			try {
				if (id > 0) {
					model.update(dto);
					ServletUtility.setSuccessMessage("Doctor updated successfully", request);
					ServletUtility.setDto(dto, request);

				} else {
					try {
						model.add(dto);
						ServletUtility.setSuccessMessage("Doctor saved successfully", request);
					} catch (DuplicateRecordException e) {
						ServletUtility.setDto(dto, request);
						ServletUtility.setErrorMessage("Doctor already exists", request);
					}
				}

			} catch (ApplicationException e) {
				ServletUtility.handleDBDown(getView(), request, response);
				return;
			} catch (DuplicateRecordException e) {
				ServletUtility.setDto(dto, request);
				ServletUtility.setErrorMessage("Doctor already exists", request);
			}
		}

//		} else if (OP_DELETE.equalsIgnoreCase(op)) {
//
//			DoctorDTO dto = (DoctorDTO) populateDTO(request);
//
//			try {
//				model.delete(dto);
//				ServletUtility.redirect(ORSView.DOCTOR_LIST_CTL, request, response);
//				return;
//
//			} catch (ApplicationException e) {
//				ServletUtility.handleDBDown(getView(), request, response);
//				return;
//			}
			
		else if (OP_DELETE.equalsIgnoreCase(op)) {
		   // pageNo = 1;
		    String[] ids = request.getParameterValues("ids"); // get selected IDs from request

		    if (ids != null && ids.length > 0) {
		        DoctorDTO deletedto = new DoctorDTO();

		        for (String id1 : ids) {
		            deletedto.setId(DataUtility.getLong(id1));
		            try {
		                model.delete(deletedto);
		            } catch (ApplicationException e) {
		                ServletUtility.handleDBDown(getView(), request, response);
		                return;
		            }
		        }

		        // Success message after deletion
		        ServletUtility.setSuccessMessage("Data Successfully Deleted!", request);
		        ServletUtility.redirect(ORSView.DOCTOR_LIST_CTL, request, response);
		        return;

		    } else {
		        // Error message if no record selected
		        ServletUtility.setErrorMessage("Select at least one record", request);
		    }
		
		
			

		} else if (OP_CANCEL.equalsIgnoreCase(op)) {

			ServletUtility.redirect(ORSView.DOCTOR_LIST_CTL, request, response);
			return;

		} else if (OP_RESET.equalsIgnoreCase(op)) {

			ServletUtility.redirect(ORSView.DOCTOR_CTL, request, response);
			return;
		}

		ServletUtility.forward(getView(), request, response);
	}

	@Override
	protected String getView() {
		return ORSView.DOCTOR_VIEW;
	}
}