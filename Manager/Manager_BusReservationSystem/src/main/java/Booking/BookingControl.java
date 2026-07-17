package Booking;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
	
public class BookingControl {


	//Connect DB
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
// Insert data Function
	public static boolean insertdata (String passengerName,String busNumber, String date ) {
		boolean isSuccess = false;
		try {
			//DB connection
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql = "INSERT INTO booking VALUES (0, '" + passengerName + "', '" + busNumber + "', '" + date + "')";
			int rs = stmt.executeUpdate(sql);
			if (rs>0) {
				isSuccess = true;
			}
			else {
				isSuccess =false;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	//get By Id
	public static List<Booking>getById(String ID){
		
		int convertedID = Integer.parseInt(ID);
		ArrayList <Booking> Booking = new ArrayList<>();
		
		try {
			//DB connection
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql= "select * from booking where id '"+convertedID+"'";
			rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				int id = rs.getInt(1);
				String passengerName = rs.getString(2);
				String busNumber = rs.getString(3);
				String date = rs.getString(4);
				
				
				Booking b = new Booking(id,passengerName,busNumber,date);
				Booking.add(b);
			}
		}
		
		
		catch (Exception e) {
		e.printStackTrace();
	}
	return Booking;	

}
	// Get All Data 
	
	public static List<Booking>getAllBooking(){
		ArrayList <Booking> bookings = new ArrayList<>();
		try {
			//DB connection
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql= "select * from booking ";
			rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				int id = rs.getInt(1);
				String passengerName = rs.getString(2);
				String busNumber = rs.getString(3);
				String date = rs.getString(4);
				
				
				Booking b = new Booking(id,passengerName,busNumber,date);
				bookings.add(b);
			}
		}
		
		
		catch (Exception e) {
		e.printStackTrace();
	}
	return bookings;
	}
	
	//Update Data
	
	public static boolean uptedate(String id,String passengerName,String busNumber, String date ) {
		try {
			//DB connection
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql = "update booking set passengerName ='"+passengerName+"',busNumber ='"+busNumber+"',date ='"+date+"'" + "where id = '"+id+"'";
			
			int rs = stmt.executeUpdate(sql);
			if (rs>0) {
				isSuccess = true;
			}
			else {
				isSuccess =false;
			}
		
		}catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	//Delete Data
	public static boolean deletedate(String id) {
		int convId =Integer.parseInt(id);
		try {
			//DB connection
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql = "delete from booking where id='"+convId+"'";
			int rs = stmt.executeUpdate(sql);
			if (rs>0) {
				isSuccess = true;
			}
			else {
				isSuccess =false;
			}
		
		}catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	

}


