package com.Manager;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ManagerDBUtil {
	
	private static  boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	
	public static List<Manager> ShowDetails(String username , String password){
		
		ArrayList<Manager> man1 = new ArrayList<>();
		
		try {
			
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "Select * from manager where M_UserName = '"+username+"' and  M_Password = '"+password+"'";
			rs = stmt.executeQuery(sql);
			
			
			if(rs.next()) {
				int id = rs.getInt(1);
    			String name = rs.getString(2);
    			String email = rs.getString(3);
    			String phone  = rs.getString(4);
    			String user = rs.getString(5);
    			String pass = rs.getString(6);
    			
    			Manager m = new Manager(id,name,email,phone,user,pass);
    			man1.add(m);
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
		return man1;
	}
	
	
	
	
	
	
	
	
	
	
	public static boolean validate (String username , String password) {
		
		
		try {
			
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			String sql = "Select * from manager where M_UserName = '"+username+"' and  M_Password = '"+password+"'";
			rs = stmt.executeQuery(sql);
			
			
			if(rs.next()) {
				isSuccess = true;
			}else {
				isSuccess = false;
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return isSuccess;
		
	}
	

	
}


  








