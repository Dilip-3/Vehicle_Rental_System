package com.wipro.vehicle.bean;
import java.util.Date;

public class VehicleBean {
	private String recordId;
	private String customerName;
	private String vehicleType;
	private Date rentalDate;
	private Date returnDate;
	private int amount;
	private String remarks ;
	
	public String getRecordId() {
		return recordId;
	}
	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public Date getRentalDate() {
		return rentalDate;
	}
	public void setRentalDate(Date rentalDate) {
		this.rentalDate = rentalDate;
	}
	public Date getReturnDate() {
		return returnDate;
	}
	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	@Override
	public String toString() {
		return "VehicleBean [recordId=" + recordId + ", customerName=" + customerName + ", vehicleType=" + vehicleType
				+ ", rentalDate=" + rentalDate + ", returnDate=" + returnDate + ", amount=" + amount + ", remarks="
				+ remarks + "]";
	}
}
