package buspkg;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;



public class noticecontrol {
	
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt =null;
	private static ResultSet rs =null;

	
	public static boolean insertdata(String notices) {
		
		boolean isSuccess =false;
			try {
				
				con=dbconnection.getConnection();
				stmt=con.createStatement();
				
				String sql="insert into notice values(0,'"+notices+"')";
				int rs =stmt.executeUpdate(sql);
				if(rs>0) {
					
					isSuccess =true;
				}
				else {
					
					isSuccess =false;
				}
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
			
	}
	
	
	public static List<noticemodel> getById (String id) {
		
		int convertedID = Integer.parseInt(id);
		
		ArrayList <noticemodel> notice = new ArrayList<>();
		
		try {
			
			con=dbconnection.getConnection();
			stmt.getConnection().createStatement();
			
			String sql = "select * from notice where id '"+convertedID+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				int Id = rs.getInt(1);
				String notices = rs.getString(2);
				
				noticemodel nm = new noticemodel(Id,notices);
				notice.add(nm);
			}
			
		}catch(Exception e) {
			
			e.printStackTrace();
			
			
		}
		return notice;
		
		
	}
	
	
	
	
	public static List<noticemodel> getAllNotice () {
		
		ArrayList <noticemodel> noticez = new ArrayList<>();
		
		
try {
			
			con=dbconnection.getConnection();
			stmt.getConnection().createStatement();
			
			String sql = "select * from notice ";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				
				int Id = rs.getInt(1);
				String notices = rs.getString(2);
				
				noticemodel nm = new noticemodel(Id,notices);
				noticez.add(nm);
			}
			
		}catch(Exception e) {
			
			e.printStackTrace();
			
			
		}
		return noticez;
	}
	
	
	
	
}
