package com.Manager;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteDriverServlet")
public class DeleteDriverServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the driver ID from the request
        String id = request.getParameter("id");

        Connection con = null;
        Statement stmt = null;

        try {
            // Establish a database connection
            con = DBConnect.getConnection();
            stmt = con.createStatement();

            // Build the SQL delete query
            String deleteSQL = "DELETE FROM drivers WHERE DriverID = " + id;

            // Execute the query
            int rowsAffected = stmt.executeUpdate(deleteSQL);

            if (rowsAffected > 0) {
                // If the deletion is successful, redirect to ManageDriversServlet
                response.sendRedirect("ManageDriversServlet");
            } else {
                // If no rows were affected, send an error message
                request.setAttribute("errorMessage", "Delete failed. Please try again.");
                request.getRequestDispatcher("DriverDetails.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Handle exceptions and forward to the error page
            request.setAttribute("errorMessage", "An error occurred while deleting. Please try again.");
            request.getRequestDispatcher("DriverDetails.jsp").forward(request, response);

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
