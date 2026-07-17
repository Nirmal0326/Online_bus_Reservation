package buspkg;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/noticeservlet")
public class noticeservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String notices= request.getParameter("notices");
		
		boolean isTrue;
		
		isTrue = noticecontrol.insertdata(notices);
		
		if(isTrue ==true) {
			
			String alertMessage ="data inserted correctly";
			response.getWriter().println("<script> alert('"+alertMessage+"'); window.location.href='NoticeGetAllServlet'</script>");
		}
		else {

			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
	}

}
}