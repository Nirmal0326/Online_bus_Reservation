package UserPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import PaymentPackage.DBconnection;

public class UserController {
	// Connect DB
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;

	// Insert data Function
	public static boolean insertdata(String name, String gmail, String password, String phone) {
		boolean isSuccess = false;
		try {
			// DB connection
			con = DBConnection.getConnection();
			stmt = con.createStatement();

			// SQL Query
			String sql = "insert into user values (0, '" + name + "','" + gmail + "','" + password + "','" + phone+ "')";
			int rs = stmt.executeUpdate(sql);
			if (rs > 0) {
				isSuccess = true;
			} else {
				isSuccess = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	//Login validate
	
	public static  List <UserModel> loginValidate(String gmail,String password) {
		ArrayList<UserModel> user = new ArrayList<>();
		try {
			// DB connection
				con = DBConnection.getConnection();
				stmt = con.createStatement();
			// SQL Query
				String sql = "SELECT * FROM user WHERE gmail ='" + gmail + "' AND password ='" + password + "'";
				 rs = stmt.executeQuery(sql);
				 
				 if (rs.next()) {
					 int id = rs.getInt(1);
					 String name =rs.getString(2);
					 String email =rs.getString(3);
					 String pass =rs.getString(4);
					 String phone =rs.getString(5);
					  
					 UserModel u = new UserModel(id,name,email,pass,phone);
					 user.add(u);
				 }
				 
	}catch (Exception e) {
		e.printStackTrace();	
	}
		return user;
}
}
