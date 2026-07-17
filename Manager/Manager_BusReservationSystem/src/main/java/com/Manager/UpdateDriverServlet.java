package com.Manager;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateDriverServlet")
public class UpdateDriverServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("id");
        String salary = request.getParameter("salary");
        String type = request.getParameter("type");

        Connection con = null;
        Statement stmt = null;
        String updateSQL = "UPDATE drivers SET D_Salary = '" + salary + "', D_Type = '" + type + "' WHERE DriverID = " + id;

        try {
            con = DBConnect.getConnection();
            stmt = con.createStatement();

            int rowsAffected = stmt.executeUpdate(updateSQL);
            if (rowsAffected > 0) {
                // If update is successful, redirect to driver list
                response.sendRedirect("ManageDriversServlet");
            } else {
                // If no rows were updated, send an error message
                request.setAttribute("errorMessage", "Update failed. Please try again.");
                request.getRequestDispatcher("DriverDetails.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Handle any exceptions by sending an error message
            request.setAttribute("errorMessage", "An error occurred while updating. Please try again.");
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
