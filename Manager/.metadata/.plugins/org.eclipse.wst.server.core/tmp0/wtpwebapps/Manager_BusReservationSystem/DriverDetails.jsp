<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Update Driver Details</title>
    <link rel="stylesheet" type="text/css" href="css/DriverDetails.css"> <!-- Link to external CSS -->
</head>
<body>
<div class="container">

    <h2>Update Driver Details</h2>
    
    <c:if test="${not empty errorMessage}">
        <p style="color:red;">${errorMessage}</p>
        <a href="ManageDriversServlet">Back to Driver List</a>
    </c:if>

    <c:if test="${empty errorMessage}">
        <form action="UpdateDriverServlet" method="post">
            <input type="hidden" name="id" value="${driver.id}"/> <!-- Hidden input for the driver ID -->
            
            <table>
                <tr>
                    <th>ID</th>
                    <td><c:out value="${driver.id}" /></td>
                </tr>
                <tr>
                    <th>Name</th>
                    <td><c:out value="${driver.name}" /></td>
                </tr>
                <tr>
                    <th>Email</th>
                    <td><c:out value="${driver.email}" /></td>
                </tr>
                <tr>
                    <th>Phone Number</th>
                    <td><c:out value="${driver.phone}" /></td>
                </tr>
                <tr>
                    <th>Username</th>
                    <td><c:out value="${driver.username}" /></td>
                </tr>
                <tr>
                    <th>Type</th>
                    <td>
                        <select name="type">
                            <option value="${driver.type}" selected>${driver.type}</option>
                            <option value="Express Driver">Express Driver</option>
                            <option value="Normal Driver">Normal Driver</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>Salary</th>
                    <td><input type="number" name="salary" value="${driver.salary}" required/></td>
                </tr>
            </table>
 <br><br><br>
            <!-- Button container for Update, Delete, Back -->
            <div class="button-container">
                <button type="submit" class="btn update-btn">Update</button>
            </div>
        </form> <br><br>

        <!-- Separate form for Delete action -->
        <form action="DeleteDriverServlet" method="post" class="button-form">
            <input type="hidden" name="id" value="${driver.id}">
            <div class="button-container">
                <button type="submit" class="btn delete-btn">Delete</button>
            </div>
            
        </form>

        <!-- Back to Driver List button -->
        <a href="ManageDriversServlet" class="button-link">
            <button type="button" class="btn back-btn">Back to Driver List</button>
        </a>
    </c:if>

</div>
</body>
</html>
