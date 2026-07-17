<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Profile</title>
 <link rel = "stylesheet" type = "text/css" href ="css/styleprofile.css">
</head>

<body>
    <div class="profile-container">
        <div class="profile-header">
            <img src="image/user1.png" alt="Profile Picture" class="profile-img">
            <h1>User Profile</h1>
        </div>

        <div class="profile-info">
            <h2>Personal Information</h2>
            <table>
                <tr>
                    <td><strong>Name:</strong></td>
                    <td id="user-name">example</td>
                </tr>
                <tr>
                    <td><strong>Email:</strong></td>
                    <td id="user-email">example@gmail.com</td>
                </tr>
                <tr>
                    <td><strong>Phone:</strong></td>
                    <td id="user-phone">+123456789</td>
                </tr>
            </table>
        </div>
    </div>
</body>
</html>