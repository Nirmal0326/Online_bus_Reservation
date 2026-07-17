<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Payment Entry Form</title>
   <link rel = "stylesheet" type = "text/css" href ="css/stylepaymentinsert.css">  
</head>
<body>

<div class="payment-form">
    <h2>Enter Payment Details</h2>


    <form action="PaymentInsertServlet" method="post">
        <table>
            <tr>
                <td>Card Number:</td>
                <td><input type="text" name="card_num" placeholder="Valid Card Number" required></td>
            </tr>
            <tr>
                <td colspan="2">
                    <div class="form-row">
                        <div class="half-width">
                            <label for="exp_date">Expiration Date</label>
                            <input type="text" name="exp_date" placeholder="MM / YY" required>
                        </div>
                        <div class="half-width">
                            <label for="cvc">CV Code</label>
                            <input type="text" name="cvc" placeholder="CVC" required>
                        </div>
                    </div>
                </td>
            </tr>
            <tr>
                <td>Card Owner:</td>
                <td><input type="text" name="holder_name" placeholder="Card Owner Name" required></td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="Confirm Payment">
                </td>
            </tr>
        </table>
    </form>
</div>

</body>
</html>
