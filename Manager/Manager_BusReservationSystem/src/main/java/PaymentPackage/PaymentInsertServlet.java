package PaymentPackage;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PaymentInsertServlet")
public class PaymentInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String holder_name = request.getParameter("holder_name");
		String card_num = request.getParameter("card_num");
		String exp_date = request.getParameter("exp_date");
		String cvc = request.getParameter("cvc");
		
		boolean isTrue;
		 isTrue = PaymentController.insertdata(holder_name, card_num, exp_date, cvc);
		 
		 if (isTrue == true) {
			 String alterMessage = "Data Insert Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');window.location.href ='GetAllPayment'</script>");
		 }
		 else {
			 RequestDispatcher dis2 =request.getRequestDispatcher("Paymentwrong.jsp");
			 dis2.forward(request,response);
			 
		 }
	}

}
