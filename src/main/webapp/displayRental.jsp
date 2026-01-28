<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.vehicle.bean.VehicleBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Rental</title>
</head>
<body>
<%
String message = (String) request.getAttribute("message");
VehicleBean vehiclebean = (VehicleBean) request.getAttribute("vehiclebean");

if (message != null) {
%>
    <h3><%= message %></h3>
    <a href="menu.html">Back To Menu</a>
<%
} else if (vehiclebean != null) {
%>
<h3>Record Details</h3>
Record ID: <%= vehiclebean.getRecordId() %><br>
Customer Name: <%= vehiclebean.getCustomerName() %><br>
Vehicle Type: <%= vehiclebean.getVehicleType() %><br>
Rental Date: <%= vehiclebean.getRentalDate() %><br>
Return Date: <%= vehiclebean.getReturnDate() %><br>
Amount: <%= vehiclebean.getAmount() %><br>
Remarks: <%= vehiclebean.getRemarks() %><br><br>
<a href="menu.html">Back To Menu</a>
<%
}
%>
</body>
</html>
