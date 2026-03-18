package service;

import java.sql.Connection;
import java.sql.PreparedStatement;

import models.order;


public class ordersesrvice {
	public Connection conn;

	public ordersesrvice() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Boolean insertion(order o) {
		Boolean f=false;
		try {
			String sql="insert into order(address,landmark,city,district,state,mobilenumber,pincode)values(?,?,?,?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			int i=pmst.executeUpdate();
			if(i==1) {
				f=true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	
	}

}
