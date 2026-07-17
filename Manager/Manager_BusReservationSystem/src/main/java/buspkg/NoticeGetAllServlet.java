package buspkg;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/NoticeGetAllServlet")
public class NoticeGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request,response);
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		List <noticemodel> allnoticez = noticecontrol.getAllNotice();
		request.setAttribute("allnoticez", allnoticez);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("noticedis.jsp");  // meka nikan desplay wenna ona eka bn//
		dispatcher.forward(request, response);
	
		
	}

	

}
