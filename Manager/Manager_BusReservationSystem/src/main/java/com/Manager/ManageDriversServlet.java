package com.Manager;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/ManageDriversServlet")
public class ManageDriversServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		List<Drivers> driDetails = DriversDBUtil.ShowDriversDetails();
		request.setAttribute("driDetails", driDetails);
		
		RequestDispatcher dis = request.getRequestDispatcher("ManageDrivers.jsp");
		dis.forward(request, response);
		
		
		
		
		
    }
	
	
	
	

}
