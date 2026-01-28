<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Rental</title>
</head>
<body>
<h3>View Rental Record</h3>
<form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="viewRecord">
    Customer Name: <input type="text" name="customerName"><br><br>
    Rental Date (yyyy-mm-dd): <input type="date" name="rentalDate"><br><br>
    <input type="submit" value="Search">
</form>
</body>
</html>