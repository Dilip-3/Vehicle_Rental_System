<%@ page import="java.util.*, com.wipro.vehicle.bean.VehicleBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String message = (String) request.getAttribute("message");
List<VehicleBean> list = (List<VehicleBean>) request.getAttribute("list");
if (message != null) {
%>
    <h3><%= message %></h3>
    <a href="menu.html">Back To Menu</a>
<%
} else {
%>
    <h3>All Rental Records</h3>
    <table border="1" cellpadding="5">
        <tr>
            <th>Record ID</th>
            <th>Customer Name</th>
            <th>Vehicle Type</th>
            <th>Rental Date</th>
            <th>Return Date</th>
            <th>Amount</th>
            <th>Remarks</th>
        </tr>
<%
for (VehicleBean b : list) {
%>
        <tr>
            <td><%= b.getRecordId() %></td>
            <td><%= b.getCustomerName() %></td>
            <td><%= b.getVehicleType() %></td>
            <td><%= b.getRentalDate() %></td>
            <td><%= b.getReturnDate() %></td>
            <td><%= b.getAmount() %></td>
            <td><%= b.getRemarks() %></td>
        </tr>
<%
}
%>
    </table>
    <br><a href="menu.html">Back To Menu</a>
<%
}
%>
</body>
</html>