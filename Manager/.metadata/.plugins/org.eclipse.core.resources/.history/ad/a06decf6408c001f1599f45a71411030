<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Manager Details</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
      <link rel="stylesheet" type="text/css" href="css/DriverDetails.css">

    
</head>
<header class="header">
    <div class="logo">
        <h1>Welcome to Bus Reservation System</h1>
    </div>
    <nav class="navbar">
        <div class="nav-item"><a href="Manageraccount.jsp" class="nav-link">Home</a></div>
        <div class="nav-item"><a href="ManageDrivers.jsp" class="nav-link">Manage Drivers</a></div>
       
        <div class="nav-item"><a href="Contactus.jsp" class="nav-link">Contact</a></div>
    </nav>
</header>

<div class="content">
    <div class="heading">Available Drivers</div>
    <div class="main-box">
        <table border="1">
            <thead>
                <tr>
                    <th>Driver ID</th>
                    <th>Driver Name</th>
                    <th>Driver Email</th>
                    <th>Driver Phone Number</th>
                    <th>Driver User Name</th>
                    <th>Driver Type</th>
                    <th>Monthly Salary</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="dri" items="${driDetails}">
                    <tr onclick="window.location.href='DriverDetailsServlet?name=${dri.name}'" style="cursor:pointer;">
                        <td>${dri.id}</td>
                        <td>${dri.name}</td>
                        <td>${dri.email}</td>
                        <td>${dri.phone}</td>
                        <td>${dri.username}</td>
                        <td>${dri.type}</td>
                        <td>${dri.salary}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
      <form action="AddDriver.jsp" method="post">
    <input type="submit" name="submit" value="Add Another Driver" class="btn">
</form>

<form action="ManageDriversServlet" method="get">
    <input type="submit" name="submit" value="Refresh" class="btn">
</form>

    </div>
</div>
</html>
