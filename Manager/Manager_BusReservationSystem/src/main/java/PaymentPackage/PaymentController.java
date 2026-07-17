	package PaymentPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PaymentController {
	
	//Connect DB
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
// Insert data Function
	public static boolean insertdata (String holder_name,String card_num, String exp_date ,String cvc ) {
		boolean isSuccess = false;
		try {
			//DB connection
			con=DBconnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql = "INSERT INTO payment_details VALUES (0, '" + holder_name + "', '" + card_num + "', '" + exp_date + "', '" + cvc + "')";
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
	public static List<PaymentModel>getById(String pID){
		
		int convertedID = Integer.parseInt(pID);
		ArrayList <PaymentModel> payment = new ArrayList<>();
		
		try {
			//DB connection
			con=DBconnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql= "select * from payment_details where pid '"+convertedID+"'";
			rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				int pid = rs.getInt(1);
				String holder_name = rs.getString(2);
				String card_num = rs.getString(3);
				String exp_date = rs.getString(4);
				String cvc = rs.getString(5);
				
				
				PaymentModel pm = new PaymentModel(pid,holder_name,card_num,exp_date,cvc);
				payment.add(pm);
			}
		}
		
		
		catch (Exception e) {
		e.printStackTrace();
	}
	return payment;	

}
	// Get All Data 
	
	public static List<PaymentModel>getAllpayment(){
		ArrayList <PaymentModel> payments = new ArrayList<>();
		try {
			//DB connection
			con=DBconnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql= "select * from payment_details ";
			rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				int pid = rs.getInt(1);
				String holder_name = rs.getString(2);
				String card_num = rs.getString(3);
				String exp_date = rs.getString(4);
				String cvc = rs.getString(5);
				
				
				PaymentModel pm = new PaymentModel(pid,holder_name,card_num,exp_date,cvc);
				payments.add(pm);
			}
		}
		
		
		catch (Exception e) {
		e.printStackTrace();
	}
	return payments;
	}
	
	//Update Data
	
	public static boolean uptedate(String pid, String holder_name,String card_num, String exp_date ,String cvc) {
		try {
			//DB connection
			con=DBconnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql = "update payment_details set holder_name ='"+holder_name+"',card_num ='"+card_num+"',exp_date ='"+exp_date+"',cvc ='"+cvc+"'"
			 + "where pid = '"+pid+"'";
			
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
	public static boolean deletedate(String pid) {
		int convId =Integer.parseInt(pid);
		try {
			//DB connection
			con=DBconnection.getConnection();
			stmt=con.createStatement();
			
			//SQL Query
			String sql = "delete from payment_details where pid='"+convId+"'";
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