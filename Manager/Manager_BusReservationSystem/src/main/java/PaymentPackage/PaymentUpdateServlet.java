package PaymentPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PaymentUpdateServlet")
public class PaymentUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		

	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String pid = request.getParameter("pid");
		String holder_name = request.getParameter("holder_name");
		String card_num = request.getParameter("card_num");
		String exp_date = request.getParameter("exp_date");
		String cvc = request.getParameter("cvc");
		
		boolean isTrue;
		 isTrue = PaymentController.uptedate(pid, holder_name, card_num, exp_date, cvc);
		 if (isTrue == true) {
			 List<PaymentModel> paymentdetails = PaymentController.getById(pid);
			 request.setAttribute("paymentdetails", paymentdetails);
			 
			 String alterMessage = "Data uptedate Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');window.location.href ='GetAllPayment'</script>");
		 }
		 else {
			 RequestDispatcher dis2 =request.getRequestDispatcher("Paymentwrong.jsp");
			 dis2.forward(request,response);
		 }
	}

}
