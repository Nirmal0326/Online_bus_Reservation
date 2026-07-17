package com.Manager;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DriverDetailsServlet")
public class DriverDetailsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the driver name from the request parameters
        String driverName = request.getParameter("name");
        String errorMessage = null; // Variable to hold any error messages
        Drivers driver = null; // Driver object to hold driver details

        // Validate the name parameter
        if (driverName != null && !driverName.isEmpty()) {
            // Fetch the driver details using the name
            driver = DriversDBUtil.getDriverByName(driverName); 

            // Check if the driver was found
            if (driver == null) {
                errorMessage = "Driver not found."; // Set error message if driver is not found
            }
        } else {
            errorMessage = "Driver name is missing."; // Handle case where name is not provided
        }

        // Set attributes for the JSP
        request.setAttribute("driver", driver); // Driver details
        request.setAttribute("errorMessage", errorMessage); // Error message

        // Forward the request to the JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("DriverDetails.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
