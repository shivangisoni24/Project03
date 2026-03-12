<%@ page import="in.co.rays.project_3.controller.DoctorCtl" %>
<%@ page import="in.co.rays.project_3.dto.DoctorDTO" %>
<%@ page import="in.co.rays.project_3.util.DataUtility" %>
<%@ page import="in.co.rays.project_3.util.ServletUtility" %>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Doctor View</title>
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
	<form action="<%=ORSView.DOCTOR_CTL%>" method="post">

		<div class="row pt-3 pb-3">
			<div class="col-md-4"></div>

			<div class="col-md-4">

				<jsp:useBean id="dto" class="in.co.rays.project_3.dto.DoctorDTO" scope="request" />

				<%
					long id = (dto.getId() != null) ? dto.getId() : 0L;
				%>

				<div class="card">
					<div class="card-body">

						<h3 class="text-center text-primary">
							<%= (id > 0) ? "Update Doctor" : "Add Doctor" %>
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

						<!-- Doctor Name -->
						<div class="form-group">
							<label><b>Doctor Name</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="name"
								placeholder="Enter Doctor Name"
								value="<%= DataUtility.getStringData(dto.getName()) %>">
							<%
								String err = ServletUtility.getErrorMessage("name", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Date of Birth -->
						<div class="form-group">
							<label><b>Date of Birth</b><span style="color:red">*</span></label>
							<input type="text" id="datepicker2" class="form-control" placeholder="Date Of Birth" name="dob"
								value="<%= (dto.getDob() != null ? DataUtility.getDateString(dto.getDob()) : "") %>">
							<%
								err = ServletUtility.getErrorMessage("dob", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Mobile -->
						<div class="form-group">
							<label><b>Mobile</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="mobile"
								placeholder="Enter Mobile Number"
								value="<%= DataUtility.getStringData(dto.getMobile()) %>">
							<%
								err = ServletUtility.getErrorMessage("mobile", request);
								if (err != null && !err.isEmpty()) { %>
								<span style="color:red"><%= err %></span>
							<% } %>
						</div>

						<!-- Expertise -->
						<div class="form-group">
							<label><b>Expertise</b><span style="color:red">*</span></label>
							<input type="text" class="form-control" name="expertise"
								placeholder="Enter Expertise"
								value="<%= DataUtility.getStringData(dto.getExpertise()) %>">
							<%
								err = ServletUtility.getErrorMessage("expertise", request);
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
								value="<%= DoctorCtl.OP_UPDATE %>">
							<input type="submit" name="operation" class="btn btn-warning"
								value="<%= DoctorCtl.OP_CANCEL %>">
							<%
								} else {
							%>
							<input type="submit" name="operation" class="btn btn-success"
								value="<%= DoctorCtl.OP_SAVE %>">
							<input type="submit" name="operation" class="btn btn-warning"
								value="<%= DoctorCtl.OP_RESET %>">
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