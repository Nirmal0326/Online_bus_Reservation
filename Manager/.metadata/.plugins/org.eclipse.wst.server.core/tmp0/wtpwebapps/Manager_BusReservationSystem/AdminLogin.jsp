<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manager Login</title>
    <link rel="stylesheet" type="text/css" href="css/managerlogin.css">
 <!-- Linking external CSS file -->
</head>
<body>

    <form class="login-form" action="AdminLoginServlet" method="post">

        <h2 class="form-title">Admin Login</h2>
        
        <label class="form-label" for="Ausername">Admin Username</label>
        <input class="form-input" type="text" id="Ausername" name="Ausername" placeholder="Enter your username">
        
        <label class="form-label" for="Apass">Admin Password</label>
        <input class="form-input" type="password" id="Apass" name="Apass" placeholder="Enter your password">
        
        <input class="form-submit" type="submit" name="submit" value="Login">

        <div class="form-footer">
            <p>For any issues, contact IT Support</p>
        </div>
    </form>

</body>
</html>
