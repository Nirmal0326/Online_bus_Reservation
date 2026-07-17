<!DOCTYPE html>
<html lang="en">
<head>
<link rel="stylesheet" href="styles.css">
<link rel="stylesheet" type="text/css" href="css/stylebooking.css">
<title>Bookings</title>
</head>
<body>
	<h2>Your Bookings</h2>

	<form action="BookingInsertServalet" method="post">
		<table>
			<tr>
				<td>Bus Number</td>
				<td><input type="text" name="busNumber"
					placeholder="Bus Number" required></td>
			</tr>
			<tr>
				<td>Passenger Name :</td>
				<td><input type="text" name="passengerName"
					placeholder="Passenger Name" required></td>
			</tr>
			<tr>
				<td>Date</td>
				<td><input type="date" name="date" required></td>
			</tr>
			<tr>
			<td colspan = "1"><input type="submit" value = "submit"></td>
			<td colspan = "1"><a href="PaymentInsert.jsp"><input type="button" value = "Pay Now"></a></td>
			</tr>
		</table>
	</form>

</body>
</html>
