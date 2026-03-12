<%@page import="in.co.rays.project_3.controller.PlacementListCtl"%>
<%@page import="in.co.rays.project_3.dto.PlacementDTO"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page import="in.co.rays.project_3.util.DataUtility"%>
<%@page import="in.co.rays.project_3.util.ServletUtility"%>
<%@page import="in.co.rays.project_3.controller.ORSView"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Placement List View</title>

<script src="<%=ORSView.APP_CONTEXT%>/js/jquery.min.js"></script>
<script src="<%=ORSView.APP_CONTEXT%>/js/CheckBox11.js"></script>

<style>
.text {
	text-align: center;
}

.p4 {
	background-image: url('<%=ORSView.APP_CONTEXT%>/img/wallp.jpg');
	background-repeat: no-repeat;
	background-attachment: fixed;
	background-size: cover;
	padding-top: 85px;
}
</style>
</head>

<body class="p4">

<%@include file="Header.jsp"%>

<div>
	<form action="<%=ORSView.PLACEMENT_LIST_CTL%>" method="post">

		<jsp:useBean id="dto" class="in.co.rays.project_3.dto.PlacementDTO" scope="request"></jsp:useBean>

		<%
			int pageNo = ServletUtility.getPageNo(request);
			int pageSize = ServletUtility.getPageSize(request);
			int index = ((pageNo - 1) * pageSize) + 1;

			List<PlacementDTO> list = ServletUtility.getList(request);
			if(list == null) list = new ArrayList<PlacementDTO>();
			Iterator<PlacementDTO> it = list.iterator();

			int nextPageSize = 0;
			Object nextSizeObj = request.getAttribute("nextListSize");
			if(nextSizeObj != null) {
				nextPageSize = DataUtility.getInt(nextSizeObj.toString());
			}

			String successMsg = ServletUtility.getSuccessMessage(request);
			String errorMsg = ServletUtility.getErrorMessage(request);
		%>

		<%
			if (list.size() != 0) {
		%>

		<center>
			<h1 class="text-light font-weight-bold pt-2">
				<span style="color:white">Placement List</span>
			</h1>
		</center>

		<!-- Success Message -->
		<%
			if(successMsg != null && !successMsg.isEmpty()){
		%>
		<div class="row">
			<div class="col-md-4"></div>
			<div class="col-md-4 alert alert-success alert-dismissible" style="background-color: #80ff80">
				<button type="button" class="close" data-dismiss="alert">&times;</button>
				<h4><span style="color:#008000"><%=successMsg%></span></h4>
			</div>
			<div class="col-md-4"></div>
		</div>
		<% } %>

		<!-- Error Message -->
		<%
			if(errorMsg != null && !errorMsg.isEmpty()){
		%>
		<div class="row">
			<div class="col-md-4"></div>
			<div class="col-md-4 alert alert-danger alert-dismissible">
				<button type="button" class="close" data-dismiss="alert">&times;</button>
				<h4><span style="color:red"><%=errorMsg%></span></h4>
			</div>
			<div class="col-md-4"></div>
		</div>
		<% } %>

		<!-- Search Section -->
		<div class="row">
			<div class="col-sm-3"></div>

			<div class="col-sm-3">
				<input type="text" name="studentName" placeholder="Enter Student Name" class="form-control"
					value="<%=ServletUtility.getParameter("studentName", request)%>">
			</div>

			<div class="col-sm-3">
				<input type="text" name="companyName" placeholder="Enter Company Name" class="form-control"
					value="<%=ServletUtility.getParameter("companyName", request)%>">
			</div>

			<div class="col-sm-2">
				<input type="submit" class="btn btn-primary btn-md" name="operation"
					value="<%=PlacementListCtl.OP_SEARCH%>">
				<input type="submit" class="btn btn-dark btn-md" name="operation"
					value="<%=PlacementListCtl.OP_RESET%>">
			</div>
		</div>

		<br>

		<!-- Placement Table -->
		<div class="table-responsive">
			<table class="table table-dark table-bordered">
				<thead>
					<tr style="background-color: #8C8C8C;">
						<th width="10%"><input type="checkbox" id="select_all" name="Select" class="text"> Select All</th>
						<th class="text">S.NO</th>
						<th class="text">Placement Code</th>
						<th class="text">Student Name</th>
						<th class="text">Company Name</th>
						<th class="text">Status</th>
						<th class="text">Edit</th>
					</tr>
				</thead>

				<tbody>
					<%
						while (it.hasNext()) {
							dto = it.next();
					%>
					<tr>
						<td align="center"><input type="checkbox" class="checkbox" name="ids" value="<%=dto.getId()%>"></td>
						<td align="center"><%=index++%></td>
						<td align="center"><%=dto.getPlacementCode()%></td>
						<td align="center"><%=dto.getStudentName()%></td>
						<td align="center"><%=dto.getCompanyName()%></td>
						<td align="center"><%=dto.getPlacementStatus()%></td>
						<td align="center"><a href="<%=ORSView.PLACEMENT_CTL%>?id=<%=dto.getId()%>">Edit</a></td>
					</tr>
					<%
						}
					%>
				</tbody>
			</table>
		</div>

		<!-- Pagination Buttons -->
		<table width="100%">
			<tr>
				<td><input type="submit" name="operation" class="btn btn-secondary btn-md"
					value="<%=PlacementListCtl.OP_PREVIOUS%>" <%=pageNo > 1 ? "" : "disabled"%>></td>

				<td><input type="submit" name="operation" class="btn btn-primary btn-md"
					value="<%=PlacementListCtl.OP_NEW%>"></td>

				<td><input type="submit" name="operation" class="btn btn-danger btn-md"
					value="<%=PlacementListCtl.OP_DELETE%>"></td>

				<td align="right"><input type="submit" name="operation" class="btn btn-secondary btn-md"
					value="<%=PlacementListCtl.OP_NEXT%>" <%= (nextPageSize != 0) ? "" : "disabled"%>></td>
			</tr>
		</table>

		<% } else { %>

		<center>
			<h1 class="text-primary font-weight-bold pt-3">Placement List</h1>
		</center>

		<br>

		<div class="row">
			<div class="col-md-4"></div>
			<%
				if(errorMsg != null && !errorMsg.isEmpty()){
			%>
			<div class="col-md-4 alert alert-danger alert-dismissible">
				<button type="button" class="close" data-dismiss="alert">&times;</button>
				<h4><span style="color:red"><%=errorMsg%></span></h4>
			</div>
			<%
				}
			%>
			<div class="col-md-4"></div>
		</div>

		<br>
		<div style="padding-left: 48%;">
			<input type="submit" name="operation" class="btn btn-primary btn-md"
				value="<%=PlacementListCtl.OP_BACK%>">
		</div>

		<% } %>

		<input type="hidden" name="pageNo" value="<%=pageNo%>">
		<input type="hidden" name="pageSize" value="<%=pageSize%>">

	</form>
</div>

<%@include file="FooterView.jsp"%>

</body>
</html>