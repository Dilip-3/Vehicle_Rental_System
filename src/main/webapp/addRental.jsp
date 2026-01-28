<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Rental</title>
</head>
<body>
<h3>Add Vehicle Rental Record</h3>
<form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="newRecord">
    Customer Name: <input type="text" name="customerName"><br><br>
    Vehicle Type: <input type="text" name="vehicleType"><br><br>
    Rental Date (yyyy-mm-dd): <input type="date" name="rentalDate"><br><br>
    Return Date (yyyy-mm-dd): <input type="date" name="returnDate"><br><br>
    Amount: <input type="number" name="amount"><br><br>
    Remarks: <input type="text" name="remarks"><br><br>
    <input type="submit" value="Submit">
</form>
</body>
</html>