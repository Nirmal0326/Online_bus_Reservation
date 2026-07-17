<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%> <!-- Add this line -->


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Driver Details</title>
    <link rel="stylesheet" type="text/css" href="css/DriverDetails.css"> <!-- Link to external CSS -->
</head>
<body>
<div class="container">

    <div class="photo-box">
        <img src="image/bus.jpg" alt="Driver Photo" id="driver-photo">
    </div>

    <table>
    
        <tr>
            <th>ID</th>
            <td><c:out value="${dri.id}" /></td>
        </tr>
        <tr>
            <th>Type</th>
            <td><c:out value="${dri.type}" /></td>
        </tr>
        <tr>
            <th>Name</th>
            <td><c:out value="${dri.name}" /></td>
        </tr>
        <tr>
            <th>Email</th>
            <td><c:out value="${dri.email}" /></td>
        </tr>
        <tr>
            <th>Phone Number</th>
            <td><c:out value="${dri.phone}" /></td>
        </tr>
        <tr>
            <th>Username</th>
            <td><c:out value="${dri.username}" /></td>
        </tr>
        <tr>
            <th>Salary</th>
            <td><c:out value="${dri.salary}" /></td>
        </tr>
    </table>
    
    
    
    <c:forEach var="dri" items="${driDetails}">
            <tr>
            
                <td>${dri.id}</td>
                <td>${dri.name}</td>
                <td>${dri.email}</td>
                <td>${dri.phone}</td>
                <td>${dri.username}</td>
                <td>${dri.type}</td>
                <td>${dri.salary}</td>
                
            </tr>
        </c:forEach>

    

    <div class="button-box">
        <button id="update-btn">Update</button>
        <button id="delete-btn">Delete</button>
    </div>
</div>
</body>
</html>
