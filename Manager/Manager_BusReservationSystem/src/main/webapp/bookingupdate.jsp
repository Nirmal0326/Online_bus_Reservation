<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update</title>
</head>
<body>
<%
String id = request.getParameter("id");
String passengerName = request.getParameter("passengerName");
String busNumber = request.getParameter("busNumber");
String date = request.getParameter("date");

%>

	<form action="BookingUpdateServalet" method="post">
		<table>
		<tr>
				<td>ID</td>
				<td><input type="text" name="id"
					placeholder="id" value ="<%=id%>" readonly></td>
			</tr>
			<tr>
				<td>Bus Number</td>
				<td><input type="text" name="busNumber"
					placeholder="Bus Number" value ="<%=busNumber%>" required></td>
			</tr>
			<tr>
				<td>Passenger Name :</td>
				<td><input type="text" name="passengerName"
					placeholder="Passenger Name" value ="<%=passengerName%>" required></td>
			</tr>
			<tr>
				<td>Date</td>
				<td><input type="date" name="date" value ="<%=date%>" required></td>
			</tr>
			<tr>
			<td colspan = "2"><input type="submit" value = "submit"></td>
			</tr>
		</table>
	</form>

</body>
</html>