<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Sign in</title>
<link rel = "stylesheet" type = "text/css" href ="css/styleRegister.css">
 
</head>
<body>
    <div class="login-container">
        <h2>Enter Login Details</h2>
        <form action="UserInsertServlet" method="post">
            <table>
                <tr>
                    <td>Name</td>
                    <td><input type="text" name="name" placeholder="name" required></td>
                </tr>
                <tr>
                    <td>G-mail</td>
                    <td><input type="text" name="gmail" placeholder="gmail" required></td>
                </tr>
                <tr>
                    <td>Password</td>
                    <td><input type="text" name="password" placeholder="password" required></td>
                </tr>
                <tr>
                    <td>Phone Number</td>
                    <td><input type="text" name="phone" placeholder="Card phone" required></td>
                </tr>
                <tr>
                    <td colspan="2">
                        <input type="submit" value="Submit">
                    </td>
                </tr>
            </table>
        </form>
    </div>
</body>
</html>