package com.wipro.vehicle.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.vehicle.bean.VehicleBean;
import com.wipro.vehicle.service.Administrator;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
        Administrator admin = new Administrator();
        if ("newRecord".equals(operation)) {
        	try {
                VehicleBean vehiclebean = new VehicleBean();
                vehiclebean.setCustomerName(request.getParameter("customerName"));
                vehiclebean.setVehicleType(request.getParameter("vehicleType"));
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date rentalDate = sdf.parse(request.getParameter("rentalDate"));
                vehiclebean.setRentalDate(rentalDate);
                String returnDateStr = request.getParameter("returnDate");
                if (returnDateStr != null && !returnDateStr.isEmpty()) {
                    vehiclebean.setReturnDate(sdf.parse(returnDateStr));
                }
                vehiclebean.setAmount(Integer.parseInt(request.getParameter("amount")));
                vehiclebean.setRemarks(request.getParameter("remarks"));
                String result = admin.addRecord(vehiclebean);
                if (result.equals("FAIL") || result.equals("Invalid Input") || result.equals("Invalid Customer Name.") ||
                        result.equals("Invalid Date.") || result.equals("Already Exists.")) {
                    response.sendRedirect("error.html");
                } else {
                    response.sendRedirect("success.html");
                }
            }
        	catch(Exception e) {
        		 response.sendRedirect("error.html");
        	}
        }
        else if ("viewRecord".equals(operation)) {
            try {
                String name = request.getParameter("customerName");
                String rentalDateStr = request.getParameter("rentalDate");
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date rentalDate = sdf.parse(rentalDateStr);
                VehicleBean vehiclebean = admin.viewRecord(name, rentalDate);
                if (vehiclebean == null) {
                    request.setAttribute("message", "No matching records exists! Please try again!");
                    request.getRequestDispatcher("displayRental.jsp").forward(request, response);
                } else {
                    request.setAttribute("vehiclebean", vehiclebean);
                    request.getRequestDispatcher("displayRental.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("message", "Error retrieving record");
                request.getRequestDispatcher("displayRental.jsp").forward(request, response);
            }
        }
        else if ("viewAllRecords".equals(operation)) {
            List<VehicleBean> list = admin.viewAllRecords();
            if (list == null || list.isEmpty()) {
                request.setAttribute("message", "No records available!");
                request.getRequestDispatcher("displayAllRentals.jsp").forward(request, response);
            } else {
                request.setAttribute("list", list);
                request.getRequestDispatcher("displayAllRentals.jsp").forward(request, response);
            }
        }
	}
}
