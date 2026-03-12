<%@page import="in.co.rays.project_3.controller.VehicleListCtl"%>
<%@page import="in.co.rays.project_3.dto.VehicleDTO"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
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
<title>Vehicle List View</title>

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
		<form action="<%=ORSView.VEHICLE_LIST_CTL%>" method="post">

			<jsp:useBean id="dto"
				class="in.co.rays.project_3.dto.VehicleDTO"
				scope="request"></jsp:useBean>

			<%
				int pageNo = ServletUtility.getPageNo(request);
				int pageSize = ServletUtility.getPageSize(request);
				int index = ((pageNo - 1) * pageSize) + 1;
				int nextPageSize = DataUtility.getInt(request.getAttribute("nextListSize").toString());
				List list = ServletUtility.getList(request);
				Iterator<VehicleDTO> it = list.iterator();
			%>

			<%
				if (list.size() != 0) {
			%>

			<center>
				<h1 class="text-light font-weight-bold pt-2">
					<font color="white">Vehicle List</font>
				</h1>
			</center>

			<!-- Success Message -->
			<div class="row">
				<div class="col-md-4"></div>
				<%
					if (!ServletUtility.getSuccessMessage(request).equals("")) {
				%>
				<div class="col-md-4 alert alert-success alert-dismissible"
					style="background-color: #80ff80">
					<button type="button" class="close" data-dismiss="alert">&times;</button>
					<h4>
						<font color="#008000"><%=ServletUtility.getSuccessMessage(request)%></font>
					</h4>
				</div>
				<%
					}
				%>
				<div class="col-md-4"></div>
			</div>

			<!-- Error Message -->
			<div class="row">
				<div class="col-md-4"></div>
				<%
					if (!ServletUtility.getErrorMessage(request).equals("")) {
				%>
				<div class="col-md-4 alert alert-danger alert-dismissible">
					<button type="button" class="close" data-dismiss="alert">&times;</button>
					<h4>
						<font color="red"><%=ServletUtility.getErrorMessage(request)%></font>
					</h4>
				</div>
				<%
					}
				%>
				<div class="col-md-4"></div>
			</div>

			<!-- Search Section -->
			<div class="row">
				<div class="col-sm-3"></div>

				<div class="col-sm-3">
					<input type="text" name="vehicleNumber"
						placeholder="Enter Vehicle Number"
						class="form-control"
						value="<%=ServletUtility.getParameter("vehicleNumber", request)%>">
				</div>

				<div class="col-sm-3">
					<input type="text" name="ownerName"
						placeholder="Enter Owner Name"
						class="form-control"
						value="<%=ServletUtility.getParameter("ownerName", request)%>">
				</div>

				<div class="col-sm-2">
					<input type="submit" class="btn btn-primary btn-md"
						name="operation"
						value="<%=VehicleListCtl.OP_SEARCH%>">

					<input type="submit" class="btn btn-dark btn-md"
						name="operation"
						value="<%=VehicleListCtl.OP_RESET%>">
				</div>
			</div>

			<br>

			<!-- Vehicle Table -->
			<div class="table-responsive">
				<table class="table table-dark table-bordered">
					<thead>
						<tr style="background-color: #8C8C8C;">
							<th width="10%"><input type="checkbox" id="select_all"
								name="Select" class="text"> Select All</th>
							</th>
							<th class="text">S.NO</th>
							<th class="text">Vehicle Number</th>
							<th class="text">Owner Name</th>
							<th class="text">Service Type</th>
							<th class="text">Service Date</th>
							<th class="text">Mechanic Name</th>
							<th class="text">Service Cost</th>
							<th class="text">Next Service Date</th>
							<th class="text">Edit</th>
						</tr>
					</thead>

					<tbody>
						<%
							while (it.hasNext()) {
								dto = it.next();
						%>
						<tr>
							<td align="center">
								<input type="checkbox"
									name="ids" class="checkbox"
									value="<%=dto.getId()%>">
							</td>

							<td align="center"><%=index++%></td>
							<td align="center"><%=dto.getVehicleNumber()%></td>
							<td align="center"><%=dto.getOwnerName()%></td>
							<td align="center"><%=dto.getServiceType()%></td>
							<td align="center">
								<%=DataUtility.getDateString(dto.getServiceDate())%>
							</td>
							<td align="center"><%=dto.getMechanicName()%></td>
							<td align="center"><%=dto.getServiceCost()%></td>
							<td align="center">
								<%=DataUtility.getDateString(dto.getNextServiceDate())%>
							</td>

							<td align="center">
								<a href="VehicleCtl?id=<%=dto.getId()%>">Edit</a>
							</td>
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
					<td>
						<input type="submit" name="operation"
							class="btn btn-secondary"
							value="<%=VehicleListCtl.OP_PREVIOUS%>"
							<%=pageNo > 1 ? "" : "disabled"%>>
					</td>

					<td>
						<input type="submit" name="operation"
							class="btn btn-primary"
							value="<%=VehicleListCtl.OP_NEW%>">
					</td>

					<td>
						<input type="submit" name="operation"
							class="btn btn-danger"
							value="<%=VehicleListCtl.OP_DELETE%>">
					</td>

					<td align="right">
						<input type="submit" name="operation"
							class="btn btn-secondary"
							value="<%=VehicleListCtl.OP_NEXT%>"
							<%=(nextPageSize != 0) ? "" : "disabled"%>>
					</td>
				</tr>
			</table>

			<%
				} else {
			%>

			<center>
				<h1 class="text-primary font-weight-bold pt-3">Vehicle List</h1>
			</center>

			<br>

			<div style="padding-left: 48%;">
				<input type="submit" name="operation"
					class="btn btn-primary"
					value="<%=VehicleListCtl.OP_BACK%>">
			</div>

			<%
				}
			%>

			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<input type="hidden" name="pageSize" value="<%=pageSize%>">

		</form>
	</div>

	<%@include file="FooterView.jsp"%>

</body>
</html>