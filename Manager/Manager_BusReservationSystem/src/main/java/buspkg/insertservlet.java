package buspkg;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/insertservlet")
public class insertservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String salarygrade=request.getParameter("salarygrade");
		String salary=request.getParameter("salary");
		String address=request.getParameter("address");
		
		
		
		boolean isTrue;
		
		isTrue =empcontrol.insertdata(name,salarygrade,salary,address);
		
		if(isTrue ==true) {
			
			
			String alertMessage ="data insert successful";
			response.getWriter().println("<script> alert('"+alertMessage+"'); window.location.href='GetAllServlet' </script>");
		}
		else {
			
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request,response); 
			
		}
		}
			
		
		
	}


