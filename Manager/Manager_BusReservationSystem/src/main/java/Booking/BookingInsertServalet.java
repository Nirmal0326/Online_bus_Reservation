package Booking;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/BookingInsertServalet")
public class BookingInsertServalet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String passengerName = request.getParameter("passengerName");
		String busNumber = request.getParameter("busNumber");
		String date = request.getParameter("date");
		
		
		boolean isTrue;
		 isTrue = BookingControl.insertdata(passengerName, busNumber, date);
		 
		 if (isTrue == true) {
			 String alterMessage = "Data Insert Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');window.location.href ='GetAllBooking'</script>");
		 }
		 else {
			 RequestDispatcher dis2 =request.getRequestDispatcher("wrong.jsp");
			 dis2.forward(request,response);
			 
		 }
		
		
	}

}
