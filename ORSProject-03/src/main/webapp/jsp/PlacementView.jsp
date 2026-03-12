<%@ page import="in.co.rays.project_3.controller.PlacementCtl" %>
<%@ page import="in.co.rays.project_3.dto.PlacementDTO" %>
<%@ page import="in.co.rays.project_3.util.DataUtility" %>
<%@ page import="in.co.rays.project_3.util.ServletUtility" %>


<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Placement View</title>
<meta name="viewport" content="width=device-width, initial-scale=1">

<style type="text/css">
.hm {
	background-image: url('<%=ORSView.APP_CONTEXT%>/img/wallp.jpg');
	background-repeat: no-repeat;
	background-attachment: fixed;
	background-size: cover;
	padding-top: 75px;
}
.alert {
	padding: 10px;
	margin: 10px 0;
}
</style>
</head>

<body class="hm">

	<div class="header">
		<%@ include file="Header.jsp" %>
	</div>

	<main>
	<form action="<%=ORSView.PLACEMENT_CTL%>" method="post">

		<div class="row pt-3 pb-3">
			<div class="col-md-4"></div>

			<div class="col-md-4">

				<jsp:useBean id="dto" class="in.co.rays.project_3.dto.PlacementDTO" scope="request" />

				<%
					// Safe check for ID
					long id = (dto.getId() != null) ? dto.getId() : 0L;
				%>

				<div class="card">
					<div class="card-body">

						<h3 class="text-center text-primary">
							<%= (id > 0) ? "Update Placement" : "Add Placement" %>
						</h3>

						<!-- Success Message -->
						<%
							String successMessage = ServletUtility.getSuccessMessage(request);
							if (successMessage != null && !successMessage.isEmpty()) {
						%>
						<div class="alert alert-success">
							<%= successMessage %>
						</div>
						<%
							}
						%>

						<!-- Error Message -->
						<%
							String errorMessage = ServletUtility.getErrorMessage(request);
							if (errorMessage != null && !errorMessage.isEmpty()) {
						%>
						<div class="alert alert-danger">
							<%= errorMessage %>
						</div>
						<%
							}
						%>

						<!-- Hidden Fields -->
						<input type="hidden" name="id" value="<%= (dto.getId() != null ? dto.getId() : "") %>">
						<input type="hidden" name="createdBy" value="<%= (dto.getCreatedBy() != null ? dto.getCreatedBy() : "") %>">
						<input type="hidden" name="modifiedBy" value="<%= (dto.getModifiedBy() != null ? dto.getModifiedBy() : "") %>">
						<input type="hidden" name="createdDatetime" value="<%= DataUtility.getTimestamp(dto.getCreatedDatetime()) %>">
						<input type="hidden" name="modifiedDatetime" value="<%= DataUtility.getTimestamp(dto.getModifiedDatetime()) %>">

						<!-- Placement Code -->
						<div class="form-group">
							<label><b>Placement Code</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="placementCode"
								placeholder="Enter Placement Code"
								value="<%= DataUtility.getStringData(dto.getPlacementCode()) %>">
							<%
								String err = ServletUtility.getErrorMessage("placementCode", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Student Name -->
						<div class="form-group">
							<label><b>Student Name</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="studentName"
								placeholder="Enter Student Name"
								value="<%= DataUtility.getStringData(dto.getStudentName()) %>">
							<%
								err = ServletUtility.getErrorMessage("studentName", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Company Name -->
						<div class="form-group">
							<label><b>Company Name</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="companyName"
								placeholder="Enter Company Name"
								value="<%= DataUtility.getStringData(dto.getCompanyName()) %>">
							<%
								err = ServletUtility.getErrorMessage("companyName", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Placement Status -->
						<div class="form-group">
							<label><b>Placement Status</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="placementStatus"
								placeholder="Enter Placement Status"
								value="<%= DataUtility.getStringData(dto.getPlacementStatus()) %>">
							<%
								err = ServletUtility.getErrorMessage("placementStatus", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Buttons -->
						<div class="text-center">
							<%
								if (id > 0) {
							%>
							<input type="submit" name="operation" class="btn btn-success"
								value="<%= PlacementCtl.OP_UPDATE %>">
							<input type="submit" name="operation" class="btn btn-warning"
								value="<%= PlacementCtl.OP_CANCEL %>">
							<%
								} else {
							%>
							<input type="submit" name="operation" class="btn btn-success"
								value="<%= PlacementCtl.OP_SAVE %>">
							<input type="submit" name="operation" class="btn btn-warning"
								value="<%= PlacementCtl.OP_RESET %>">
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

	<%@ include file="FooterView.jsp" %>

</body>
</html>