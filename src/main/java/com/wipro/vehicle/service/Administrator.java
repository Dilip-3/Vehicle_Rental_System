package com.wipro.vehicle.service;
import com.wipro.vehicle.util.InvalidInputException;
import java.util.Date;
import java.util.List;
import com.wipro.vehicle.bean.VehicleBean;
import com.wipro.vehicle.dao.VehicleDAO;

public class Administrator {
	 public String addRecord(VehicleBean vehiclebean) {
		 try {
	            if (vehiclebean == null || vehiclebean.getCustomerName() == null || vehiclebean.getRentalDate() == null) {                
	                throw new InvalidInputException();
	            }
	            if (vehiclebean.getCustomerName().length() < 2) {
	                return "Invalid Customer Name.";
	            }
	            if (vehiclebean.getRentalDate() == null) {
	                return "Invalid Date.";
	            }
	            VehicleDAO dao = new VehicleDAO();
	            if (dao.recordExists(vehiclebean.getCustomerName(), vehiclebean.getRentalDate())) {
	                return "Already Exists.";
	            }
	            String id = dao.generateRecordID(vehiclebean.getCustomerName(), vehiclebean.getRentalDate());
	            vehiclebean.setRecordId(id);
	            String result = dao.createRecord(vehiclebean);
	            return result;
		 }
		 catch(InvalidInputException e) {
			 return "Invalid Input";
		 }
		 catch(Exception e) {
			 return "Fail";
		 }
	 }
	 public VehicleBean viewRecord(String customerName, Date rentalDate) {
	        VehicleDAO dao = new VehicleDAO();
	        return dao.fetchRecord(customerName, rentalDate);
	    }
	 public List<VehicleBean> viewAllRecords() {
	        VehicleDAO dao = new VehicleDAO();
	        return dao.fetchAllRecords();
	    }
}
