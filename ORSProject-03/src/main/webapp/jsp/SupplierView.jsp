<%@page import="in.co.rays.project_3.controller.SupplierCtl"%>
<%@page import="in.co.rays.project_3.util.DataUtility"%>
<%@page import="in.co.rays.project_3.util.ServletUtility"%>
<%@page import="in.co.rays.project_3.util.HTMLUtility"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Supplier View</title>
<meta name="viewport" content="width=device-width, initial-scale=1">

<style type="text/css">
.hm {
	background-image: url('<%=ORSView.APP_CONTEXT%>/img/wallp.jpg');
	background-repeat: no-repeat;
	background-attachment: fixed;
	background-size: cover;
	padding-top: 75px;
}
</style>

<!-- jQuery (required for datepicker) -->
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<!-- jQuery UI for datepicker -->
<link rel="stylesheet" href="https://code.jquery.com/ui/1.13.2/themes/base/jquery-ui.css">
<script src="https://code.jquery.com/ui/1.13.2/jquery-ui.js"></script>

</head>

<body class="hm">

	<div class="header">
		<%@include file="Header.jsp"%>
		<%@include file="calendar.jsp"%>
	</div>

	<main>
	<form action="<%=ORSView.SUPPLIER_CTL%>" method="post">

		<div class="row pt-3 pb-3">
			<div class="col-md-4"></div>

			<div class="col-md-4">

				<jsp:useBean id="dto" class="in.co.rays.project_3.dto.SupplierDTO"
					scope="request"></jsp:useBean>

				<div class="card">
					<div class="card-body">

						<%
							long id = DataUtility.getLong(request.getParameter("id"));
							if (dto.getId() != null && dto.getId() > 0) {
						%>
						<h3 class="text-center text-primary">Update Supplier</h3>
						<%
							} else {
						%>
						<h3 class="text-center text-primary">Add Supplier</h3>
						<%
							}
						%>

						<!-- Success Message -->
						<%
							if (!ServletUtility.getSuccessMessage(request).equals("")) {
						%>
						<div class="alert alert-success alert-dismissible">
							<button type="button" class="close" data-dismiss="alert">&times;</button>
							<%=ServletUtility.getSuccessMessage(request)%>
						</div>
						<%
							}
						%>

						<!-- Error Message -->
						<%
							if (!ServletUtility.getErrorMessage(request).equals("")) {
						%>
						<div class="alert alert-danger alert-dismissible">
							<button type="button" class="close" data-dismiss="alert">&times;</button>
							<%=ServletUtility.getErrorMessage(request)%>
						</div>
						<%
							}
						%>

						<input type="hidden" name="id" value="<%=dto.getId()%>"> <input
							type="hidden" name="createdBy" value="<%=dto.getCreatedBy()%>">
						<input type="hidden" name="modifiedBy"
							value="<%=dto.getModifiedBy()%>"> <input type="hidden"
							name="createdDatetime"
							value="<%=DataUtility.getTimestamp(dto.getCreatedDatetime())%>">
						<input type="hidden" name="modifiedDatetime"
							value="<%=DataUtility.getTimestamp(dto.getModifiedDatetime())%>">

						<!-- Supplier Name -->
						<div class="form-group">
							<label><b>Supplier Name</b><span style="color: red;">*</span></label>
							<input type="text" class="form-control" name="supplierName"
								placeholder="Enter Supplier Name"
								value="<%=DataUtility.getStringData(dto.getSupplierName())%>">
							<font color="red"> <%=ServletUtility.getErrorMessage("supplierName", request)%>
							</font>
						</div>

						<!-- Mobile Number -->
						<div class="form-group">
							<label><b>Mobile Number</b><span style="color: red;">*</span></label>
							<input type="text" class="form-control" name="mobileNumber"
								placeholder="Enter Mobile Number"
								value="<%=DataUtility.getStringData(dto.getMobileNumber())%>">
							<font color="red"> <%=ServletUtility.getErrorMessage("mobileNumber", request)%>
							</font>
						</div>

						<!-- City -->
						<div class="form-group">
							<label><b>City</b><span style="color: red;">*</span></label> <input
								type="text" class="form-control" name="city"
								placeholder="Enter City"
								value="<%=DataUtility.getStringData(dto.getCity())%>"> <font
								color="red"> <%=ServletUtility.getErrorMessage("city", request)%>
							</font>
						</div>

						<!-- Shipping Date -->
						<div class="form-group">
							<label><b>Shipping Date</b><span style="color: red;">*</span></label>
							<input type="text" 
							      id="datepicker2" 
							       class="form-control"
							     
								name="shippingDate" 
								placeholder="Enter Shipping Date"
								readonly="readonly"
								value="<%=DataUtility.getDateString(dto.getShippingDate())%>">
							<font color="red"> <%=ServletUtility.getErrorMessage("shippingDate", request)%>
							</font>
						</div>

						<!-- Buttons -->
						<div class="text-center">

							<%
								if (id > 0) {
							%>

							<input type="submit" name="operation" class="btn btn-success"
								value="<%=SupplierCtl.OP_UPDATE%>"> <input type="submit"
								name="operation" class="btn btn-warning"
								value="<%=SupplierCtl.OP_CANCEL%>">

							<%
								} else {
							%>

							<input type="submit" name="operation" class="btn btn-success"
								value="<%=SupplierCtl.OP_SAVE%>"> <input type="submit"
								name="operation" class="btn btn-warning"
								value="<%=SupplierCtl.OP_RESET%>">

							<%
								}
							%>

						</div>

					</div>
				</div>
			</div>
			<div class="col-md-4"></div>
		</div>

	</form>
	</main>

	<%@ include file="calendar.jsp"%>
	<%@include file="FooterView.jsp"%>

</body>
</html>