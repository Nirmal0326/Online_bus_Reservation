package PaymentPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PaymentDeleteServlet")
public class PaymentDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String pid = request.getParameter("pid");
		boolean isTrue;
		isTrue = PaymentController.deletedate(pid);
		 if (isTrue == true) {
			 String alterMessage = "Data Delete Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');"+"window.location.href ='GetAllPayment';</script>");
		 }
		 else {
			 List<PaymentModel> paymentDetails = PaymentController.getById(pid);
			 request.setAttribute("paymentDetails",paymentDetails);
			 
			 RequestDispatcher dispacher =request.getRequestDispatcher("wrong.jsp");
			 dispacher.forward(request,response);
			 
		 }
	}

}
