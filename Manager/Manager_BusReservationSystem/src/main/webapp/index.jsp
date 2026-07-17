<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Online Bus Ticket Reservation system</title>
<link rel = "stylesheet" type = "text/css" href ="css/styleindex.css">

</head>
<body>
	<!-- Header Section -->
	<header class="header">

		<nav>
			<ul>
			    <li><a href="index.jsp">Home</a></li>
				<li><a href="login.jsp">Log in</a></li>
				<li><a href="Register.jsp">Sign Up</a></li>
			</ul>
		</nav>
		<div class="booking-form">
			<h1>ONLINE BUS TICKET RESERVATION SYSTEM</h1>

			<form action="#" method="post">
				<input type="text" placeholder="From" required> <input
					type="text" placeholder="To" required> <input type="date"
					placeholder="Travel Date" required>
				<button type="submit">Search Buses</button>
			</form>
		</div>
	</header>

	<!-- About Us Section -->
	<section class="about-us">
		<div class="about-text">
		<a href="booking.jsp" ><button>Book Ticket</button></a><br>
			<h2>About Us !</h2>
			<p>We offer online bus ticket booking services across the
				country. Our platform allows users to easily search for bus routes
				and reserve seats online, providing convenience and safety. Our
				partners include industry leaders such as Hands Global Holdings and
				Sri Lanka Transport Board, ensuring a safe and reliable travel
				experience.</p>

			<br>

			
		</div>
	</section>

	<!-- Feedback and News Section -->
	<section class="feedback-news">
		<div class="feedback">
			<img src="image/bus.png" alt="Feedback">
			<h3>Feedback</h3>
		</div>
		<div class="news">
			<img src="image/busstop1.png" alt="News">
			<h3>News</h3>
		</div>
	</section>
	<footer class="footer">
		<div class="footer-container">
			<div class="row">
				<div class="footer-col">
					<h4>company</h4>
					<ul>
						<li><a href="#">about us</a></li>
						<li><a href="#">our services</a></li>
						<li><a href="#">privacy policy</a></li>
					</ul>
				</div>
				<div class="footer-col">
					<h4>get help</h4>
					<ul>
						<li><a href="#">FAQ</a></li>
						<li><a href="#">Contact Us</a></li>
						<li><a href="#">Help and Support</a></li>
						<li><a href="#">Voting status</a></li>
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
</body>
</html>

