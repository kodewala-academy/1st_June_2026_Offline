
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Zepto - Order Status</title>

<style>
body {
	margin: 0;
	padding: 0;
	font-family: Arial, sans-serif;
	background: #f5f0ff;
	display: flex;
	justify-content: center;
	align-items: center;
	min-height: 100vh;
}

.container {
	background: white;
	width: 420px;
	padding: 30px;
	border-radius: 18px;
	box-shadow: 0 5px 25px rgba(0, 0, 0, 0.1);
}

.logo {
	text-align: center;
	font-size: 36px;
	font-weight: bold;
	color: #6c1a9b;
}

.subtitle {
	text-align: center;
	color: #888;
	font-size: 13px;
	margin-bottom: 25px;
}

h2 {
	text-align: center;
	color: #333;
	margin-bottom: 25px;
}

.order-info {
	background: #faf7ff;
	padding: 18px;
	border-radius: 12px;
}

.detail {
	padding: 12px 5px;
	border-bottom: 1px solid #eee;
	font-size: 15px;
	color: #555;
}

.detail:last-child {
	border-bottom: none;
}

.label {
	font-weight: bold;
	color: #333;
}

.status {
	color: #6c1a9b;
	font-weight: bold;
}

.message {
	margin-top: 20px;
	padding: 15px;
	background: #f1e5ff;
	color: #58118a;
	border-radius: 10px;
	text-align: center;
	font-weight: bold;
}

.footer {
	text-align: center;
	color: #999;
	font-size: 12px;
	margin-top: 25px;
}
</style>

</head>

<body>

	<div class="container">

		<div class="logo">zepto</div>
		<div class="subtitle">Groceries delivered at lightning speed!</div>

		<h2>📦 Order Details</h2>

		<div class="order-info">

			<div class="detail">
				<span class="label">Order ID :</span> ${orderResponse.orderId}
			</div>

			<div class="detail">
				<span class="label">Order Number :</span>
				${orderResponse.orderNumber}
			</div>

			<div class="detail">
				<span class="label">Order Status :</span> <span class="status">
					${orderResponse.orderStatus} </span>
			</div>

			<div class="detail">
				<span class="label">Payment Status :</span> <span class="status">
					${orderResponse.paymentStatus} </span>
			</div>

		</div>

		<div class="message">${orderResponse.message}</div>

		<div class="footer">Thank you for shopping with Zepto!</div>

	</div>

</body>
</html>
