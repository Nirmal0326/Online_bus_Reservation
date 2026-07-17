package com.Manager;

import java.sql.Connection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DriversDBUtil {
	
	//private static  boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	private static  boolean isSuccess;
	
	
	public static List<Drivers> ShowDriversDetails(){
		
		ArrayList<Drivers> Driver1 = new ArrayList<>();
		
		try {
			
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "Select * from drivers ";
			rs = stmt.executeQuery(sql);
			
			
			while (rs.next()) {
	            int id = rs.getInt(1);           // Get DriverID
	            String name = rs.getString(2);    // Get D_Name
	            String email = rs.getString(3);   // Get D_Email
	            String phone = rs.getString(4);   // Get D_Phone
	            String user = rs.getString(5);    // Get D_Username
	            String pass = rs.getString(6);    // Get D_Password
	            String type = rs.getString(7); 
	            String salary = rs.getString(8); // Get D_Type

	            // Create a Drivers object and add it to the list
	            Drivers d = new Drivers(id, name, email, phone, user, pass, type,salary);
	            Driver1.add(d);
	        }
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
		return Driver1;
	}
	
	
	
	
	public static boolean updateDriverDetails(int id, String type , String salary) {
		
		try {
			
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			
			
			String sql = "UPDATE drivers set  D_Type='"+type+"' D_Salary = '"+salary+"'" + "where DriverID = '"+id+"'";
			
			int RS = stmt.executeUpdate(sql);
			
			if(RS>0) {
				
				isSuccess = true;
				
				
				
				
			}else {
				isSuccess=false;
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
		
		return isSuccess;
	}
	
	
	 
	 
	 
	 
	 
	public static Drivers getDriverByName(String name) {
	    Drivers driver = null;
	    Connection con = null;
	    Statement stmt = null;
	    ResultSet rs = null;

	    try {
	        con = DBConnect.getConnection();
	        stmt = con.createStatement();
	        
	        // Use a prepared statement to prevent SQL injection
	        String sql = "SELECT * FROM drivers WHERE D_Name = '" + name + "'";
	        rs = stmt.executeQuery(sql);

	        if (rs.next()) {
	            // Map the result to a Drivers object
	            int id = rs.getInt("DriverID");
	            String email = rs.getString("D_Email");
	            String phone = rs.getString("D_Phone");
	            String username = rs.getString("D_Username");
	            String password = rs.getString("D_Password");
	            String type = rs.getString("D_Type");
	            String salary = rs.getString("D_Salary"); // Assuming you have a salary column

	            driver = new Drivers(id, name, email, phone, username, password, type, salary);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace(); // Log any exceptions
	    }
	    return driver; // Return the driver object or null if not found
	}


	}
	
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
