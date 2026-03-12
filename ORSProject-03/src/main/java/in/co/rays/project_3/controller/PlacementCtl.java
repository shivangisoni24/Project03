package in.co.rays.project_3.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.co.rays.project_3.dto.BaseDTO;
import in.co.rays.project_3.dto.PlacementDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.ModelFactory;
import in.co.rays.project_3.model.PlacementModelInt;
import in.co.rays.project_3.util.DataUtility;
import in.co.rays.project_3.util.DataValidator;
import in.co.rays.project_3.util.PropertyReader;
import in.co.rays.project_3.util.ServletUtility;

@WebServlet(urlPatterns = { "/ctl/PlacementCtl" })
public class PlacementCtl extends BaseCtl {

    public static final String OP_SAVE = "Save";
    public static final String OP_UPDATE = "Update";
    public static final String OP_DELETE = "Delete";
    public static final String OP_CANCEL = "Cancel";
    public static final String OP_RESET = "Reset";

    @Override
    protected boolean validate(HttpServletRequest request) {

        boolean pass = true;

        if (DataValidator.isNull(request.getParameter("placementCode"))) {
            request.setAttribute("placementCode", PropertyReader.getValue("error.require", "Placement Code"));
            pass = false;
        }

        if (DataValidator.isNull(request.getParameter("studentName"))) {
            request.setAttribute("studentName", PropertyReader.getValue("error.require", "Student Name"));
            pass = false;
        }

        if (DataValidator.isNull(request.getParameter("companyName"))) {
            request.setAttribute("companyName", PropertyReader.getValue("error.require", "Company Name"));
            pass = false;
        }

        if (DataValidator.isNull(request.getParameter("placementStatus"))) {
            request.setAttribute("placementStatus", PropertyReader.getValue("error.require", "Placement Status"));
            pass = false;
        }

        return pass;
    }

    @Override
    protected BaseDTO populateDTO(HttpServletRequest request) {

        PlacementDTO dto = new PlacementDTO();

        dto.setId(DataUtility.getLong(request.getParameter("id")));
        dto.setPlacementCode(DataUtility.getString(request.getParameter("placementCode")));
        dto.setStudentName(DataUtility.getString(request.getParameter("studentName")));
        dto.setCompanyName(DataUtility.getString(request.getParameter("companyName")));
        dto.setPlacementStatus(DataUtility.getString(request.getParameter("placementStatus")));

        populateBean(dto, request);

        return dto;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = DataUtility.getString(request.getParameter("operation"));
        long id = DataUtility.getLong(request.getParameter("id"));

        PlacementModelInt model = ModelFactory.getInstance().getPlacementModel();

        if (id > 0 || op != null) {
            try {
                PlacementDTO dto = model.findByPK(id);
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
        PlacementModelInt model = ModelFactory.getInstance().getPlacementModel();
        long id = DataUtility.getLong(request.getParameter("id"));

        if (OP_SAVE.equalsIgnoreCase(op) || OP_UPDATE.equalsIgnoreCase(op)) {

            PlacementDTO dto = (PlacementDTO) populateDTO(request);

            try {

                if (id > 0) {
                    model.update(dto);
                    ServletUtility.setSuccessMessage("Placement updated successfully", request);
                } else {
                    model.add(dto);
                    ServletUtility.setSuccessMessage("Placement added successfully", request);
                }

                ServletUtility.setDto(dto, request);

            } catch (ApplicationException e) {
                ServletUtility.handleDBDown(getView(), request, response);
                return;

            } catch (DuplicateRecordException e) {
                ServletUtility.setDto(dto, request);
                ServletUtility.setErrorMessage("Placement already exists", request);
            }

        } else if (OP_DELETE.equalsIgnoreCase(op)) {

            PlacementDTO dto = (PlacementDTO) populateDTO(request);

            try {
                model.delete(dto);
                ServletUtility.redirect(ORSView.PLACEMENT_LIST_CTL, request, response);
                return;

            } catch (ApplicationException e) {
                ServletUtility.handleDBDown(getView(), request, response);
                return;
            }

        } else if (OP_CANCEL.equalsIgnoreCase(op)) {

            ServletUtility.redirect(ORSView.PLACEMENT_LIST_CTL, request, response);
            return;

        } else if (OP_RESET.equalsIgnoreCase(op)) {

            ServletUtility.redirect(ORSView.PLACEMENT_CTL, request, response);
            return;
        }

        ServletUtility.forward(getView(), request, response);
    }

    @Override
    protected String getView() {
        return ORSView.PLACEMENT_VIEW;
    }
}