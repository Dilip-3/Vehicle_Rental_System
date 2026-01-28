package com.wipro.vehicle.dao;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import com.wipro.vehicle.bean.VehicleBean;
import com.wipro.vehicle.util.DBUtil;

public class VehicleDAO {
	Connection con=DBUtil.getConnection();
	public String createRecord(VehicleBean vehicleBean) {
		String result="FAIL";
		try {
		PreparedStatement pst=con.prepareStatement("INSERT INTO VEHICLE_RENTAL_TB VALUES(?,?,?,?,?,?,?)");
		pst.setString(1, vehicleBean.getRecordId());
        pst.setString(2, vehicleBean.getCustomerName());
        pst.setString(3, vehicleBean.getVehicleType());
        pst.setDate(4, new java.sql.Date(vehicleBean.getRentalDate().getTime()));
        pst.setDate(5, new java.sql.Date(vehicleBean.getReturnDate().getTime()));
        pst.setInt(6, vehicleBean.getAmount());
        pst.setString(7,vehicleBean.getRemarks());
        int row=pst.executeUpdate();
        if(row>0)result=vehicleBean.getRecordId();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return result;
	}
	public VehicleBean fetchRecord(String customerName, Date rentalDate) {
		VehicleBean vehicleBean = null;
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM VEHICLE_RENTAL_TB WHERE CUSTOMERNAME=? AND RENTALDATE=?");
            ps.setString(1, customerName);
            ps.setDate(2, new java.sql.Date(rentalDate.getTime()));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
            	vehicleBean = new VehicleBean();
            	vehicleBean.setRecordId(rs.getString(1));
            	vehicleBean.setCustomerName(rs.getString(2));
            	vehicleBean.setVehicleType(rs.getString(3));
            	vehicleBean.setRentalDate(rs.getDate(4));
            	vehicleBean.setReturnDate(rs.getDate(5));
            	vehicleBean.setAmount(rs.getInt(6));
            	vehicleBean.setRemarks(rs.getString(7));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return vehicleBean;
    }
	public String generateRecordID(String customerName, Date rentalDate) {
		String recordID="";
		try {
            DateFormat format = new SimpleDateFormat("yyyyMMdd");
            String dateStr = format.format(rentalDate);
            String prefix = customerName.substring(0, 2).toUpperCase();
            PreparedStatement ps = con.prepareStatement("SELECT VEHICLE_RENTAL_SEQ.NEXTVAL FROM DUAL");
            ResultSet rs = ps.executeQuery();
            rs.next();
            int seq = rs.getInt(1);
            String seqFormatted = String.format("%02d", seq);
            recordID = dateStr + prefix + seqFormatted;
        } catch (Exception e) {
            System.out.println(e);
        }
        return recordID;
	}
	public boolean recordExists(String customerName, Date rentalDate) {
        VehicleBean bean = fetchRecord(customerName, rentalDate);
        return bean != null;
    }
	public List<VehicleBean> fetchAllRecords(){
		List<VehicleBean> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM VEHICLE_RENTAL_TB");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                VehicleBean bean = new VehicleBean();
                bean.setRecordId(rs.getString(1));
                bean.setCustomerName(rs.getString(2));
                bean.setVehicleType(rs.getString(3));
                bean.setRentalDate(rs.getDate(4));
                bean.setReturnDate(rs.getDate(5));
                bean.setAmount(rs.getInt(6));
                bean.setRemarks(rs.getString(7));
                list.add(bean);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return list;
	}
}
