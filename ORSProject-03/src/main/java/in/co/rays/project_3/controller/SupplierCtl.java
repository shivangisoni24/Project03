package in.co.rays.project_3.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.co.rays.project_3.dto.BaseDTO;
import in.co.rays.project_3.dto.SupplierDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.ModelFactory;
import in.co.rays.project_3.model.SupplierModelInt;
import in.co.rays.project_3.util.DataUtility;
import in.co.rays.project_3.util.DataValidator;
import in.co.rays.project_3.util.PropertyReader;
import in.co.rays.project_3.util.ServletUtility;

@WebServlet(urlPatterns = { "/ctl/SupplierCtl" })
public class SupplierCtl extends BaseCtl {

    @Override
    protected boolean validate(HttpServletRequest request) {

        boolean pass = true;

        if (DataValidator.isNull(request.getParameter("supplierName"))) {
            request.setAttribute("supplierName",
                    PropertyReader.getValue("error.require", "Supplier Name"));
            pass = false;
        }

        if (DataValidator.isNull(request.getParameter("mobileNumber"))) {
            request.setAttribute("mobileNumber",
                    PropertyReader.getValue("error.require", "Mobile Number"));
            pass = false;
        } else if (!DataValidator.isMobileNo(request.getParameter("mobileNumber"))) {
            request.setAttribute("mobileNumber",
                    PropertyReader.getValue("error.invalid", "Mobile Number"));
            pass = false;
        }

        if (DataValidator.isNull(request.getParameter("city"))) {
            request.setAttribute("city",
                    PropertyReader.getValue("error.require", "City"));
            pass = false;
        }

        if (DataValidator.isNull(request.getParameter("shippingDate"))) {
            request.setAttribute("shippingDate",
                    PropertyReader.getValue("error.require", "Shipping Date"));
            pass = false;
        } else if (!DataValidator.isDate(request.getParameter("shippingDate"))) {
            request.setAttribute("shippingDate",
                    PropertyReader.getValue("error.date", "Shipping Date"));
            pass = false;
        }

        return pass;
    }

    @Override
    protected BaseDTO populateDTO(HttpServletRequest request) {

        SupplierDTO dto = new SupplierDTO();

        dto.setId(DataUtility.getLong(request.getParameter("id")));
        dto.setSupplierName(DataUtility.getString(request.getParameter("supplierName")));
        dto.setMobileNumber(DataUtility.getString(request.getParameter("mobileNumber")));
        dto.setCity(DataUtility.getString(request.getParameter("city")));
        dto.setShippingDate(DataUtility.getDate(request.getParameter("shippingDate")));

        populateBean(dto, request);

        return dto;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = DataUtility.getString(request.getParameter("operation"));
        long id = DataUtility.getLong(request.getParameter("id"));

        SupplierModelInt model = ModelFactory.getInstance().getSupplierModel();

        if (id > 0 || op != null) {

            SupplierDTO dto;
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

        SupplierModelInt model = ModelFactory.getInstance().getSupplierModel();
        long id = DataUtility.getLong(request.getParameter("id"));

        if (OP_SAVE.equalsIgnoreCase(op) || OP_UPDATE.equalsIgnoreCase(op)) {

            SupplierDTO dto = (SupplierDTO) populateDTO(request);

            try {

                if (id > 0) {
                    model.update(dto);
                    ServletUtility.setSuccessMessage("Supplier updated successfully", request);
                } else {
                    model.add(dto);
                    ServletUtility.setSuccessMessage("Supplier added successfully", request);
                }

                ServletUtility.setDto(dto, request);

            } catch (ApplicationException e) {
                ServletUtility.handleDBDown(getView(), request, response);
                return;

            } catch (DuplicateRecordException e) {
                ServletUtility.setDto(dto, request);
                ServletUtility.setErrorMessage("Supplier already exists", request);
            }

        } else if (OP_DELETE.equalsIgnoreCase(op)) {

            SupplierDTO dto = (SupplierDTO) populateDTO(request);

            try {
                model.delete(dto);
                ServletUtility.redirect(ORSView.SUPPLIER_LIST_CTL, request, response);
                return;

            } catch (ApplicationException e) {
                ServletUtility.handleDBDown(getView(), request, response);
                return;
            }

        } else if (OP_CANCEL.equalsIgnoreCase(op)) {

            ServletUtility.redirect(ORSView.SUPPLIER_LIST_CTL, request, response);
            return;

        } else if (OP_RESET.equalsIgnoreCase(op)) {

            ServletUtility.redirect(ORSView.SUPPLIER_CTL, request, response);
            return;
        }

        ServletUtility.forward(getView(), request, response);
    }

    @Override
    protected String getView() {
        return ORSView.SUPPLIER_VIEW;
    }
}
