package Booking;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BookingUpdateServalet")
public class BookingUpdateServalet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = request.getParameter("id");
		String passengerName = request.getParameter("passengerName");
		String busNumber = request.getParameter("busNumber");
		String date = request.getParameter("date");
		
		
		boolean isTrue;
		 isTrue = BookingControl.uptedate(id, passengerName, busNumber, date);
		 if (isTrue == true) {
			 List<Booking> bookingdetails = BookingControl.getById(id);
			 request.setAttribute("bookingdetails", bookingdetails);
			 
			 String alterMessage = "Data uptedate Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');window.location.href ='GetAllBooking'</script>");
		 }
		 else {
			 RequestDispatcher dis2 =request.getRequestDispatcher("wrong.jsp");
			 dis2.forward(request,response);
		 }
	}

}
