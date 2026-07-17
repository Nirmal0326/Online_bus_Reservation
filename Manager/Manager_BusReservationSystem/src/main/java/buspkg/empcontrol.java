package buspkg;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class empcontrol {

	//connect to DB
	
	private static boolean isSuccess;
	private static Connection con =null;
	private static Statement stmt =null;
	private static ResultSet rs =null;
	
	public static boolean insertdata(String name,String salarygrade, String salary, String address) {
		
	boolean isSuccess = false;
	try	{
		
		con=dbconnection.getConnection();
		stmt=con.createStatement();
		
		String sql = "insert into employee(name, salarygrade, salary, address) values('"+name+"', '"+salarygrade+"', '"+salary+"', '"+address+"')";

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
	
	public static List<emplmodel> getbyid (String Id) {
		
		int convertedID = Integer.parseInt(Id);
		
		ArrayList <emplmodel> empl = new ArrayList<>();
		
		try {
			
			con=dbconnection.getConnection();
			stmt=con.createStatement();
			
			String sql="select * from employee where id = '"+convertedID+"'";
			
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String salarygrade = rs.getString(3);
				String salary = rs.getString(4);
				String address = rs.getString(5);
				
				emplmodel emp = new emplmodel(id,name,salarygrade,salary,address);
				empl.add(emp);
			}
			
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
		return empl;
		}

	
	
	public static List<emplmodel> getAllemp() {
		
		ArrayList <emplmodel> empls = new ArrayList<>();

		try {
			
			con=dbconnection.getConnection();
			stmt=con.createStatement();
			
			String sql="select * from employee";
			
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String salarygrade = rs.getString(3);
				String salary = rs.getString(4);
				String address = rs.getString(5);
				
				emplmodel emp = new emplmodel(id,name,salarygrade,salary,address);
				empls.add(emp);
			}
			
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
		return empls;
		
		

	}
	
	
	//update data ( anneeee)
	
	
	
    public static boolean updatedata(String id,String name ,String salarygrade ,String salary ,String address) {
    	boolean isSuccess = false; 
    
		try {
    		con=dbconnection.getConnection();
    		stmt=con.createStatement();
    		
    		//db connection
    		
    		String sql ="update employee set name='"+name+"',salarygrade='"+salarygrade+"',salary='"+salary+"',address='"+address+"'"+"where id='"+id+"' ";	
    		
    		int  rs = stmt.executeUpdate(sql);
    		if(rs>0) {
    			isSuccess = true;
    		}
    		else {
    			
    			isSuccess = false;
    		}
    		
    		
    	}
    	catch(Exception e) {
    		
    		e.printStackTrace();
    	}
    
    	return isSuccess;
    
    }




// delete data ( onna hodeee)



public static boolean deletedata(String id) {
	boolean isSuccess = false; 
	
	int  convID = Integer.parseInt(id);
	try {
		
		// db connection
		
		con=dbconnection.getConnection();
		stmt=con.createStatement();
		String sql ="Delete from employee where id='"+convID+"'";
		int rs = stmt.executeUpdate(sql);
		
		if(rs> 0) {
			
			isSuccess = true;
			
		}
		else {
			
			isSuccess = false;
		}
		
				
	}
	catch(Exception e) {
		e.printStackTrace();
		
	}
	return isSuccess;
}
}




