<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Table</title>
    <link rel="stylesheet" type="text/css" href="css1/admin.css">
    
    
    
    
<style>


.header {
	background-image: url('image1/backg1.png');
    background-position: center;
	background-size: cover;
	padding: 90px 50px;
	text-align: center;
	position: relative;
	height: 40px;
}

.header nav ul {
	list-style: none;
	padding: 0;
	display: flex;
	justify-content: flex-end;
}

.header nav ul li {
	margin-left: 20px;
}

.header nav ul li a {
	color: black;
	text-decoration: none;
	font-weight:bold;
}

.booking-form h1 {
	margin-bottom: 20px;
	color: black;
	font-family:Playfair;
	font-size:50px;
	
	
}

.booking-form form {
	display: flex;
	justify-content: center;
	gap: 10px;
	
	
	
}

.booking-form input, .booking-form button {
	padding: 10px;
	border: none;
	border-radius: 5px;
}

.booking-form button {
	background-color: #001F3F;
	color: white;
	cursor: pointer;
	
}

/* About Us Section */
.about-us {
	background-color: #808D7C;
	color: 33372C;
	padding: 50px;
	text-align: center;
}

.about-us h2 {
	margin-bottom: 20px;
}

.about-us p {
	max-width: 600px;
	margin: 0 auto;
}

.about-us button {
	background-color: #001F3F;
	color: white;
	padding: 10px 20px;
	border: none;
	cursor: pointer;
	border-radius: 5px;
}

/* Feedback and News Section */
.feedback-news {
	display: flex;
	justify-content: center;
	gap: 50px;
	padding: 50px ;
	background-color: white;
}

.feedback-news div {
	text-align: center;
}

.feedback-news img {
	max-width: 400px;
	max-lenth:1000px
}

.feedback-news h3 {
	margin-top: 10px;
}




/* footer */
.footer-container {
	max-width: 1170px;
	margin: 10px;
}

.row {
	display: flex;
	flex-wrap: wrap;
}


ul {
	list-style: none;
}

.footer {
	background-color: #808D7C;
	padding: 10px 0;
}

.footer-col {
	width: 33%;
	padding: 0 15px;
}

.footer-col h4 {
	font-size: 18px;
	color: #33372C;
	text-transform: capitalize;
	margin-bottom: 35px;
	font-weight: 500;
	position: relative;
}

.footer-col h4::before {
	content: '';
	position: absolute;
	left: 0;
	bottom: -10px;
	background-color: #e91e63;
	height: 2px;
	box-sizing: border-box;
	width: 50px;
}

.footer-col ul li:not(:last-child) {
	margin-bottom: 5px;
}

.footer-col ul li a {
	font-size: 16px;
	text-transform: capitalize;
	color: #33372C;
	text-decoration: none;
	font-weight: 300;
	color: #33372C;
	display: block;
	transition: all 0.3s ease;
}

.footer-col ul li a:hover {
	color: #33372C;
	padding-left: 8px;
}

.footer-col .social-links a img {
	display: inline-block;
	height: 40px;
	width: 40px;
	background-color: rgba(255, 255, 255, 0.2);
	margin: 0 10px 10px 0;
	text-align: center;
	line-height: 40px;
	border-radius: 50%;
	color: #33372C;
	transition: all 0.5s ease;
}

.footer-col .social-links a img:hover {
	color: #33372C;
	background-color: #33372C;
}

</style>
    
    
    
</head>
<body>





<header class="header">
		<nav>
			<ul>
			    <li><a href="adminhome.jsp">Home</a></li>
				<li><a href="insert.jsp">Insert Employee</a></li>
				<li><a href="NoticeGetAllServlet">View notices</a></li>
				<li><a href="notice.jsp">Add notices</a></li>
			</ul>
		</nav>
	
	</header>




<h2 style="text-align: center;">Employee Table</h2>
<hr> <br><br>
<!-- Search Input -->

<p style="text-align: center;">
<input type="text" id="searchInput" placeholder="Search..." />
</p>



<!-- Table Structure -->
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Salary Grade</th>
        <th>Salary</th>
        <th>Address</th>
        <th>Action</th>
    </tr>

    <c:forEach var="empls" items="${allemp}">
        <tr>
            <td>${empls.id}</td>
            <td>${empls.name}</td>
            <td>${empls.salarygrade}</td>
            <td>${empls.salary}</td>
            <td>${empls.address}</td>
            <td class="action-buttons">
                <!-- Update Button -->
                <a href="update.jsp?id=${empls.id}&name=${empls.name}&salarygrade=${empls.salarygrade}&salary=${empls.salary}&address=${empls.address}">
                    <button>Update</button>
                </a>

                <!-- Delete Form -->
                <form action="deleteservlet" method="post">
                    <input type="hidden" name="id" value="${empls.id}">
                    <button>Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<script>
function filterTable() {
    var input, filter, table, tr, td, i, txtValue;
    input = document.getElementById("searchInput");
    filter = input.value.toUpperCase();
    table = document.querySelector("table");
    tr = table.getElementsByTagName("tr");

    for (i = 1; i < tr.length; i++) { // Start from 1 to skip header
        tr[i].style.display = "none"; // Hide all rows initially
        td = tr[i].getElementsByTagName("td");
        for (var j = 0; j < td.length; j++) {
            if (td[j]) {
                txtValue = td[j].textContent || td[j].innerText;
                if (txtValue.toUpperCase().indexOf(filter) > -1) {
                    tr[i].style.display = ""; // Show row if match found
                    break;
                }
            }
        }
    }
}

document.getElementById("searchInput").addEventListener("input", filterTable);
</script>

<br><br><br><br>


<footer class="footer">
		<div class="footer-container">
			<div class="row">
				<div class="footer-col">
					<h4>company</h4>
					<ul>
						<li><a href="#">about this</a></li>
						
						<li><a href="#">privacy policy</a></li>
					</ul>
				</div>
				<div class="footer-col">
					<h4>get help</h4>
					<ul>
						<li><a href="#">FAQ</a></li>
						<li><a href="#">Contact Us</a></li>
						<li><a href="#">Help and Support</a></li>
						<li><a href="#">IT Support</a></li>
						<li><a href="#">Terms and Condition</a></li>
					</ul>
				</div>

				<div class="footer-col">
					<h4>follow us</h4>
					<div class="social-links">
						<a href="#"><img src="image1/facebook-logo-3.png"></a> <a
							href="#"><img src="image1/twitter.jpeg"></a> <a href="#"><img
							src="image1/instagram.png"></a> <a href="#"><img
							src="image1/linkdin.png"></a>
					</div>
				</div>
			</div>
		</div>
	</footer>




</body>
</html>
