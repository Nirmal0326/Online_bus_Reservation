package com.Manager;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
  // Unused import -> causes yellow underline


@WebServlet("/UpdateManagerServlet")
public class UpdateManagerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve form parameters
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Update the manager details in the database
        Manager manager = new Manager(id, name, email, phone, username, password);
        boolean isUpdated = ManagerDBUtil.updateManager(manager);

        if (isUpdated) {
            // Redirect to the manager details page with updated data
            response.sendRedirect("ManagerDetailsServlet");
        } else {
            // Handle update failure (e.g., show an error message)
            request.setAttribute("error", "Update failed. Please try again.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("ManagerDetails.jsp");
            dispatcher.forward(request, response);
        }
    }
}
