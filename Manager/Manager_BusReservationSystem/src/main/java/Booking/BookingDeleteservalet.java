package Booking;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BookingDeleteservalet")
public class BookingDeleteservalet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String id = request.getParameter("id");
		boolean isTrue;
		isTrue = BookingControl.deletedate(id);
		 if (isTrue == true) {
			 String alterMessage = "Data Delete Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');"+"window.location.href ='GetAllBooking';</script>");
		 }
		 else {
			 List<Booking> bookingDetails = BookingControl.getById(id);
			 request.setAttribute("bookingDetails",bookingDetails);
			 
			 RequestDispatcher dispacher =request.getRequestDispatcher("wrong.jsp");
			 dispacher.forward(request,response);
			 
		 }
	
	}

}
