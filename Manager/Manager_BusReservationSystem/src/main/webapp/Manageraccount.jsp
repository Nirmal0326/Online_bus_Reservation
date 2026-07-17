<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 

<html>
<head>
    
    <meta charset="UTF-8">
    <title>Manager Details</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
 <header class="header">
        <div class="logo">
            <h1>Welcome to Bus Reservation System</h1>
        </div>
        <nav class="navbar">
            <div class="nav-item"><a href="#home" class="nav-link">Home</a></div>
            <div class="nav-item"><a href="ManageDriversServlet" class="nav-link">Manage Drivers</a></div>
           
            <div class="nav-item"><a href="Contactus.jsp" class="nav-link">Contact</a></div>
        </nav>
    </header>
    
     <div class="content">
        <div class="heading">Manage your details </div>
        <div class="main-box">

    <table border="1">
        <c:forEach var="man" items="${manDetails}">
            <!-- Setting variables for each manager attribute -->
       
            <!-- Displaying the set variables in the table rows -->
            <tr> 
                <td>Manager ID</td>
                <td>${man.id}</td>
            </tr>
            <tr>
                <td>Manager Name</td>
                <td>${man.name}</td>
            </tr>
            <tr>
                <td>Manager Email</td>
                <td>${man.email}</td>
            </tr>
            <tr>
                <td>Manager Phone Number</td>
                <td>${man.phone}</td>
            </tr>
            <tr>
                <td>Manager User Name</td>
                <td>${man.username}</td>
            </tr>
            <tr>
                <td>Manager Password</td>
                <td>${man.password}</td>
            </tr>
        </c:forEach>
    </table>
    
     </div>
    </div>
   
   
    <footer class="footer">
        <p>&copy; 2024 CompanyName. All Rights Reserved.</p>
        <div class="social-icons">
            <a href="#" class="social-link">Facebook</a> |
            <a href="#" class="social-link">Twitter</a> |
            <a href="#" class="social-link">LinkedIn</a>
        </div>
    </footer>
</body>
</html>
