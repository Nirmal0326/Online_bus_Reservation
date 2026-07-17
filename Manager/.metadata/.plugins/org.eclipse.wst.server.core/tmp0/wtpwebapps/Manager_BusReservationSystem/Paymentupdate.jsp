<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Payment Details</title>
 <link rel = "stylesheet" type = "text/css" href ="css/stylePaymentUpdate.css">
  
    </head>
<body>
	<%
	String pid = request.getParameter("pid");
	String holder_name = request.getParameter("holder_name");
	String card_num = request.getParameter("card_num");
	String exp_date = request.getParameter("exp_date");
	String cvc = request.getParameter("cvc");
	%>

<div class="update-form">
    <h2>Update Payment Details</h2>

    <form action="PaymentUpdateServlet" method="post">
        <table>
            <tr>
                <td>PaymentID:</td>
                <td><input type="text" id="pid" name="pid" value="<%=pid%>" readonly></td>
            </tr>
            <tr>
                <td>Card Owner:</td>
                <td><input type="text" name="holder_name" value="<%=holder_name%>" required></td>
            </tr>
            <tr>
                <td>Card Number:</td>
                <td><input type="text" name="card_num" value="<%=card_num%>" required></td>
            </tr>
            <tr>
                <td>Expiration Date:</td>
                <td><input type="text" name="exp_date" value="<%=exp_date%>" required></td>
            </tr>
            <tr>
                <td>CV Code:</td>
                <td><input type="text" name="cvc" value="<%=cvc%>" required></td>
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