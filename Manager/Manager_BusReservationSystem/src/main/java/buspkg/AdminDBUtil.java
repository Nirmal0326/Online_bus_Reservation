package buspkg;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AdminDBUtil {
	
	private static  boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	
	public static List<Admin> ShowDetails(String username , String password){
		
		ArrayList<Admin> man1 = new ArrayList<>();
		
		try {
			
			con = dbconnection.getConnection();
			stmt = con.createStatement();
			String sql = "Select * from Admin where A_UserName = '"+username+"' and  A_Password = '"+password+"'";
			rs = stmt.executeQuery(sql);
			
			
			if(rs.next()) {
				int id = rs.getInt(1);
    			String name = rs.getString(2);
    			String email = rs.getString(3);
    			String phone  = rs.getString(4);
    			String user = rs.getString(5);
    			String pass = rs.getString(6);
    			
    			Admin a = new Admin(id,name,email,phone,user,pass);
    			man1.add(a);
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		
		return man1;
	}
	
	
	
	
	
	
	
	
	
	
	public static boolean validate (String username , String password) {
		
		
		try {
			
			con = dbconnection.getConnection();
			stmt = con.createStatement();
			String sql = "Select * from Admin where A_UserName = '"+username+"' and  A_Password = '"+password+"'";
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




