<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add New Driver</title>
    <link rel="stylesheet" type="text/css" href="css/addDriver.css"> <!-- Link to external CSS file -->
</head>
<body>

<div class="container">
    <form action="AddDriverServlet" method="post">
        <h3 class="form-title">Add New Driver</h3>
        
        <label for="name" class="form-label">Name:</label>
        <input type="text" id="name" name="name" class="form-input" required>
        
        <label for="email" class="form-label">Email:</label>
        <input type="email" id="email" name="email" class="form-input" required>
        
        <label for="phone" class="form-label">Phone:</label>
        <input type="text" id="phone" name="phone" class="form-input" required>
        
        <label for="username" class="form-label">Username:</label>
        <input type="text" id="username" name="username" class="form-input" required>
        
        <label for="password" class="form-label">Password:</label>
        <input type="password" id="password" name="password" class="form-input" required>
        
 
        
        <input type="submit" name="submit" value="Add Driver" class="form-submit-btn">
    </form>
</div>

</body>
</html>
