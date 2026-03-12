<%@page import="in.co.rays.project_3.controller.VehicleCtl"%>
<%@page import="in.co.rays.project_3.util.DataUtility"%>
<%@page import="in.co.rays.project_3.util.ServletUtility"%>
<%@page import="in.co.rays.project_3.util.HTMLUtility"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Vehicle View</title>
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

<!-- jQuery -->
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<!-- jQuery UI -->
<link rel="stylesheet" href="https://code.jquery.com/ui/1.13.2/themes/base/jquery-ui.css">
<script src="https://code.jquery.com/ui/1.13.2/jquery-ui.js"></script>

<script>
$(function() {
    // Bind datepicker to Service Date and Next Service Date
    $("#serviceDate, #nextServiceDate").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        showAnim: 'slideDown'
    });
});
</script>

</head>

<body class="hm">

<div class="header">
	<%@include file="Header.jsp"%>
</div>

<main>
<form action="<%=ORSView.VEHICLE_CTL%>" method="post">

<div class="row pt-3 pb-3">
<div class="col-md-4"></div>
<div class="col-md-4">

<jsp:useBean id="dto" class="in.co.rays.project_3.dto.VehicleDTO" scope="request"/>

<div class="card">
<div class="card-body">

<%
long id = DataUtility.getLong(request.getParameter("id"));
if (dto.getId() != null && dto.getId() > 0) {
%>
<h3 class="text-center text-primary">Update Vehicle</h3>
<%
} else {
%>
<h3 class="text-center text-primary">Add Vehicle</h3>
<%
}
%>

<!-- Success & Error Messages -->
<%
if (!ServletUtility.getSuccessMessage(request).equals("")) {
%>
<div class="alert alert-success"><%=ServletUtility.getSuccessMessage(request)%></div>
<%
}
if (!ServletUtility.getErrorMessage(request).equals("")) {
%>
<div class="alert alert-danger"><%=ServletUtility.getErrorMessage(request)%></div>
<%
}
%>

<input type="hidden" name="id" value="<%=dto.getId()%>">

<!-- Vehicle Number -->
<div class="form-group">
<label><b>Vehicle Number</b><span style="color:red;">*</span></label>
<input type="text" class="form-control" name="vehicleNumber"
placeholder="Enter Vehicle Number"
value="<%=DataUtility.getStringData(dto.getVehicleNumber())%>">
<font color="red"><%=ServletUtility.getErrorMessage("vehicleNumber", request)%></font>
</div>

<!-- Owner Name -->
<div class="form-group">
<label><b>Owner Name</b></label>
<input type="text" class="form-control" name="ownerName"
placeholder="Enter Owner Name"
value="<%=DataUtility.getStringData(dto.getOwnerName())%>">
</div>

<!-- Service Type -->
<div class="form-group">
<label><b>Service Type</b></label>
<input type="text" class="form-control" name="serviceType"
placeholder="Enter Service Type"
value="<%=DataUtility.getStringData(dto.getServiceType())%>">
</div>

<!-- Service Date -->
<div class="form-group">
<label><b>Service Date</b></label>
<input type="text"  id="datepicker2" name="serviceDate" class="form-control"
placeholder="Select Service Date"
readonly="readonly"
value="<%=DataUtility.getDateString(dto.getServiceDate())%>">
</div>

<!-- Mechanic Name -->
<div class="form-group">
<label><b>Mechanic Name</b></label>
<input type="text" class="form-control" name="mechanicName"
placeholder="Enter Mechanic Name"
value="<%=DataUtility.getStringData(dto.getMechanicName())%>">
</div>

<!-- Service Cost -->
<div class="form-group">
<label><b>Service Cost</b></label>
<input type="text" class="form-control" name="serviceCost"
placeholder="Enter Service Cost"
value="<%=DataUtility.getStringData(dto.getServiceCost())%>">
</div>

<!-- Next Service Date -->
<div class="form-group">
<label><b>Next Service Date</b></label>
<input type="text"  id="datepicker" name="nextServiceDate" class="form-control"
placeholder="Select Next Service Date"
readonly="readonly"
value="<%=DataUtility.getDateString(dto.getNextServiceDate())%>">
</div>

<!-- Buttons -->
<div class="text-center">
<%
if (id > 0) {
%>
<input type="submit" name="operation" class="btn btn-success" value="<%=VehicleCtl.OP_UPDATE%>">
<input type="submit" name="operation" class="btn btn-warning" value="<%=VehicleCtl.OP_CANCEL%>">
<%
} else {
%>
<input type="submit" name="operation" class="btn btn-success" value="<%=VehicleCtl.OP_SAVE%>">
<input type="submit" name="operation" class="btn btn-warning" value="<%=VehicleCtl.OP_RESET%>">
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