package UserPackage;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import UserPackage.UserController;

@WebServlet("/UserInsertServlet")
public class UserInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String gmail = request.getParameter("gmail");
		String password = request.getParameter("password");
		String phone = request.getParameter("phone");
		
		boolean isTrue;
		 isTrue = UserController.insertdata(name, gmail, password, phone);
		 
		 if (isTrue == true) {
			 String alterMessage = "Register Successful";
			 response.getWriter().println("<script> alert ('"+alterMessage+"');window.location.href ='index.jsp'</script>");
		 }
		 else {
			 RequestDispatcher dis2 =request.getRequestDispatcher("Paymentwrong.jsp");
			 dis2.forward(request,response);
			 
		 }
	}
	}


