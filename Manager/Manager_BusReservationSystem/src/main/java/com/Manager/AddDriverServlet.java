package com.Manager;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddDriverServlet")
public class AddDriverServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
  
        Connection con = null;
        Statement stmt = null;

        try {
            // Establish a database connection
            con = DBConnect.getConnection();
            stmt = con.createStatement();

            // Build the SQL insert query
            String sql = "INSERT INTO drivers (D_Name, D_Email, D_Phone, D_Username, D_Password) VALUES ('"
                    + name + "', '" + email + "', '" + phone + "', '" + username + "', '" + password + "' )";

            // Execute the query
            int result = stmt.executeUpdate(sql);

            if (result > 0) {
                // If insert is successful, redirect to ManageDrivers.jsp
                response.sendRedirect("ManageDriversServlet");
            } else {
                // If insertion fails, send an error message
                request.setAttribute("errorMessage", "Failed to add the driver. Please try again.");
                request.getRequestDispatcher("ManageDrivers.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Handle exceptions and forward to the error page
            request.setAttribute("errorMessage", "An error occurred while adding the driver. Please try again.");
            request.getRequestDispatcher("ManageDrivers.jsp").forward(request, response);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
