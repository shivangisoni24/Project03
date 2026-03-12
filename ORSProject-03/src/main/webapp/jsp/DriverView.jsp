<%-- <%@page import="in.co.rays.project_3.controller.DriverCtl"%>
<%@page import="in.co.rays.project_3.util.DataUtility"%>
<%@page import="in.co.rays.project_3.util.ServletUtility"%>
<%@page import="in.co.rays.project_3.controller.ORSView"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Driver View</title>

<style>
.hm {
	background-image: url('<%=ORSView.APP_CONTEXT%>/img/wallp.jpg');
	background-repeat: no-repeat;
	background-size: cover;
	padding-top: 75px;
}
</style>

</head>

<body class="hm">

<%@include file="Header.jsp"%>

<form action="<%=ORSView.DRIVER_CTL%>" method="post">

<div class="container pt-4">

<jsp:useBean id="dto" class="in.co.rays.project_3.dto.DriverDTO" scope="request"></jsp:useBean>

<%
long id = DataUtility.getLong(request.getParameter("id"));
if(dto.getId()!=null && dto.getId()>0){
%>

<h3 class="text-center text-primary">Update Driver</h3>

<%}else{ %>

<h3 class="text-center text-primary">Add Driver</h3>

<%} %>


<input type="hidden" name="id" value="<%=dto.getId()%>">


<!-- Driver Code -->

<div class="form-group">

<label><b>Driver Code</b></label>

<input type="text"
name="driverCode"
class="form-control"
value="<%=DataUtility.getStringData(dto.getDriverCode())%>">

<font color="red">
<%=ServletUtility.getErrorMessage("driverCode", request)%>
</font>

</div>


<!-- Driver Name -->

<div class="form-group">

<label><b>Driver Name</b></label>

<input type="text"
name="driverName"
class="form-control"
value="<%=DataUtility.getStringData(dto.getDriverName())%>">

<font color="red">
<%=ServletUtility.getErrorMessage("driverName", request)%>
</font>

</div>


<!-- Mobile Number -->

<div class="form-group">

<label><b>Mobile Number</b></label>

<input type="text"
name="mobileNo"
class="form-control"
value="<%=DataUtility.getStringData(dto.getMobileNo())%>">

<font color="red">
<%=ServletUtility.getErrorMessage("mobileNo", request)%>
</font>

</div>


<!-- Driver Status -->

<div class="form-group">

<label><b>Driver Status</b></label>

<input type="text"
name="driverStatus"
class="form-control"
value="<%=DataUtility.getStringData(dto.getDriverStatus())%>">

<font color="red">
<%=ServletUtility.getErrorMessage("driverStatus", request)%>
</font>

</div>


<div class="text-center">

<%
if(id>0){
%>

<input type="submit"
name="operation"
value="<%=DriverCtl.OP_UPDATE%>"
class="btn btn-success">

<input type="submit"
name="operation"
value="<%=DriverCtl.OP_CANCEL%>"
class="btn btn-warning">

<%
}else{
%>

<input type="submit"
name="operation"
value="<%=DriverCtl.OP_SAVE%>"
class="btn btn-success">

<input type="submit"
name="operation"
value="<%=DriverCtl.OP_RESET%>"
class="btn btn-warning">

<%
}
%>

</div>

</div>

</form>

<%@include file="FooterView.jsp"%>

</body>
</html> --%>






<%@page import="in.co.rays.project_3.controller.DriverCtl"%>
<%@page import="in.co.rays.project_3.util.DataUtility"%>
<%@page import="in.co.rays.project_3.util.ServletUtility"%>
<%@page import="in.co.rays.project_3.controller.ORSView"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Driver View</title>
<meta name="viewport" content="width=device-width, initial-scale=1">

<style>
.hm {
	background-image: url('<%=ORSView.APP_CONTEXT%>/img/wallp.jpg');
	background-repeat: no-repeat;
	background-size: cover;
	padding-top: 75px;
}
</style>
</head>

<body class="hm">

<div class="header">
	<%@include file="Header.jsp"%>
</div>

<main>
<form action="<%=ORSView.DRIVER_CTL%>" method="post">

<div class="row pt-3 pb-3">
    <div class="col-md-4"></div>
    <div class="col-md-4">

        <jsp:useBean id="dto" class="in.co.rays.project_3.dto.DriverDTO" scope="request"/>

        <div class="card">
            <div class="card-body">

                <%
                long id = DataUtility.getLong(request.getParameter("id"));
                if(dto.getId() != null && dto.getId() > 0){
                %>
                    <h3 class="text-center text-primary">Update Driver</h3>
                <%
                } else {
                %>
                    <h3 class="text-center text-primary">Add Driver</h3>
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

                <!-- Driver Code -->
                <div class="form-group">
                    <label><b>Driver Code</b><span style="color:red;">*</span></label>
                    <input type="text" class="form-control" name="driverCode"
                           placeholder="Enter Driver Code"
                           value="<%=DataUtility.getStringData(dto.getDriverCode())%>">
                    <font color="red"><%=ServletUtility.getErrorMessage("driverCode", request)%></font>
                </div>

                <!-- Driver Name -->
                <div class="form-group">
                    <label><b>Driver Name</b></label>
                    <input type="text" class="form-control" name="driverName"
                           placeholder="Enter Driver Name"
                           value="<%=DataUtility.getStringData(dto.getDriverName())%>">
                    <font color="red"><%=ServletUtility.getErrorMessage("driverName", request)%></font>
                </div>

                <!-- Mobile Number -->
                <div class="form-group">
                    <label><b>Mobile Number</b></label>
                    <input type="text" class="form-control" name="mobileNo"
                           placeholder="Enter Mobile Number"
                           value="<%=DataUtility.getStringData(dto.getMobileNo())%>">
                    <font color="red"><%=ServletUtility.getErrorMessage("mobileNo", request)%></font>
                </div>

                <!-- Driver Status -->
                <div class="form-group">
                    <label><b>Driver Status</b></label>
                    <input type="text" class="form-control" name="driverStatus"
                           placeholder="Enter Driver Status"
                           value="<%=DataUtility.getStringData(dto.getDriverStatus())%>">
                    <font color="red"><%=ServletUtility.getErrorMessage("driverStatus", request)%></font>
                </div>

                <!-- Buttons -->
                <div class="text-center">
                    <%
                    if(id > 0){
                    %>
                        <input type="submit" name="operation" class="btn btn-success" value="<%=DriverCtl.OP_UPDATE%>">
                        <input type="submit" name="operation" class="btn btn-warning" value="<%=DriverCtl.OP_CANCEL%>">
                    <%
                    } else {
                    %>
                        <input type="submit" name="operation" class="btn btn-success" value="<%=DriverCtl.OP_SAVE%>">
                        <input type="submit" name="operation" class="btn btn-warning" value="<%=DriverCtl.OP_RESET%>">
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

<%@include file="FooterView.jsp"%>

</body>
</html>