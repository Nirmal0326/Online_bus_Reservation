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
        <c:forEach var="Adm" items="${AdmDetails}">
            <!-- Setting variables for each manager attribute -->
       
            <!-- Displaying the set variables in the table rows -->
            <tr> 
                <td>Admin ID</td>
                <td>${Adm.id}</td>
            </tr>
            <tr>
                <td>Admin Name</td>
                <td>${Adm.name}</td>
            </tr>
            <tr>
                <td>Admin Email</td>
                <td>${Adm.email}</td>
            </tr>
            <tr>
                <td>Admin Phone Number</td>
                <td>${Adm.phone}</td>
            </tr>
            <tr>
                <td>Admin User Name</td>
                <td>${Adm.username}</td>
            </tr>
            <tr>
                <td>Admin Password</td>
                <td>${Adm.password}</td>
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
