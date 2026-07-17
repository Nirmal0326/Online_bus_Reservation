<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment</title>
<link rel="stylesheet" type="text/css" href="css/payment.css">
    
    
<style>


.header {
	background-image: url('image/backg1.png');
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


   table {
        border-collapse: collapse;
        width: 100%;
        max-width: 900px;
        background-color: #C1CFA1;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        border-radius: 10px;
        overflow: hidden;
    }

    th, td {
        padding: 12px 15px;
        text-align: left;
    }

    th {
        background-color: #5F6F65;
        color: white;
        font-weight: bold;
    }

    tr:nth-child(even) {
        background-color: #f9f9f9;
    }

    tr:hover {
        background-color: #f9f9f9;
    }

    td {
        color: #555;
    }

</style>
    


</head>


    <body>
    
    
    
    

<header class="header">
		<nav>
			<ul>
			    <li><a href="#">Home</a></li>
				<li><a href="#">Log in</a></li>
				<li><a href="Register.jsp">Sign Up</a></li>
			</ul>
		</nav>
	
	</header>
    
    
    
 <h2 style="text-align: center;">Payment Table</h2>
 <hr> <br><br><br><br>
		<table>
		<tr>
			<th>PaymentID</th>
			<th>HolderName</th>
			<th>Card Number</th>
			<th>Exp.date</th>
			<th>CVC</th>
			<th>Action</th>
		</tr>
		<c:forEach var="payment" items="${allpayment}">
			<tr>
				<td>${payment.pid}</td>
				<td>${payment.holder_name}</td>
				<td>${payment.card_num}</td>
				<td>${payment.exp_date}</td>
				<td>${payment.cvc}</td> 
				
				
				<td>
				<a href ="Paymentupdate.jsp?pid=${payment.pid}&holder_name=${payment.holder_name}&card_num=${payment.card_num}&exp_date=${payment.exp_date}&cvc=${payment.cvc}">
				<button>Update</button>
				</a>
				
				<form action ="PaymentDeleteServlet" method = "post">
				<input type="hidden" name="pid" value="${payment.pid}">
				<button >Delete</button>
				</form>
				
				</td>
			</tr>
		</c:forEach>
	</table>
	
	
	
	
	
	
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
						<a href="#"><img src="image/facebook-logo-3.png"></a> <a
							href="#"><img src="image/twitter.jpeg"></a> <a href="#"><img
							src="image/instagram.png"></a> <a href="#"><img
							src="image/linkdin.png"></a>
					</div>
				</div>
			</div>
		</div>
	</footer>
	
	<br><br><br><br>
	</body>
	</html>
