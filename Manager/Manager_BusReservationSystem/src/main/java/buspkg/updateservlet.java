package buspkg;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/updateservlet")
public class updateservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
		String id=request.getParameter("id");
		String name=request.getParameter("name");
		String salarygrade=request.getParameter("salarygrade");
		String salary=request.getParameter("salary");
		String address=request.getParameter("address");
		
		boolean isTrue;
		isTrue = empcontrol.updatedata(id,name,salarygrade,salary,address);
		
if(isTrue ==true) {
			
	         List<emplmodel> emp =empcontrol.getbyid(id);
	         request.setAttribute("emp", emp);
	         
			
			String alertMessage ="data update successful";
			response.getWriter().println("<script> alert('"+alertMessage+"'); window.location.href='GetAllServlet' </script>");
		}
		else {
			
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request,response); 
			
		}
		
	
	}

}
