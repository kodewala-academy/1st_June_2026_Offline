
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page isELIgnored="false"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Rapido - Booking Confirmation</title>

<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: Arial, sans-serif;
    }

    body {
        background: #f5f5f5;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .confirmation-container {
        width: 420px;
        background: white;
        border-radius: 18px;
        overflow: hidden;
        box-shadow: 0 8px 30px rgba(0,0,0,0.12);
    }

    .header {
        background: #ffcc00;
        padding: 30px;
        text-align: center;
        color: #111;
    }

    .header h1 {
        font-size: 28px;
        font-weight: 800;
    }

    .header p {
        margin-top: 8px;
        font-size: 14px;
    }

    .content {
        padding: 30px;
        text-align: center;
    }

    .success-icon {
        font-size: 55px;
        margin-bottom: 15px;
    }

    .content h2 {
        color: #222;
        margin-bottom: 10px;
    }

    .content p {
        color: #777;
        font-size: 14px;
        margin-bottom: 25px;
    }

    .details {
        background: #fffbea;
        padding: 20px;
        border-radius: 10px;
        text-align: left;
    }

    .detail-row {
        display: flex;
        justify-content: space-between;
        padding: 12px 0;
        border-bottom: 1px solid #eee2b5;
        font-size: 14px;
    }

    .detail-row:last-child {
        border-bottom: none;
    }

    .detail-row span {
        color: #777;
    }

    .detail-row strong {
        color: #222;
    }

    .status {
        color: #16803c !important;
        font-weight: bold;
    }

    .footer {
        text-align: center;
        padding: 15px;
        font-size: 12px;
        color: #888;
        background: #fafafa;
    }
</style>

</head>

<body>

<div class="confirmation-container">

    <div class="header">
        <h1>RAPIDO</h1>
        <p>Your ride, your way!</p>
    </div>

    <div class="content">

        <div class="success-icon">✅</div>

        <h2>Booking Confirmed!</h2>

        <p>Your booking request has been processed successfully.</p>

        <div class="details">

            <div class="detail-row">
                <span>Customer Name</span>
                <strong>${bookingResponse.customerName}</strong>
            </div>

            <div class="detail-row">
                <span>Booking ID</span>
                <strong>${bookingResponse.bookingId}</strong>
            </div>

            <div class="detail-row">
                <span>Booking Status</span>
                <strong class="status">
                    ${bookingResponse.bookingStatus}
                </strong>
            </div>

        </div>

    </div>

    <div class="footer">
        © 2026 Rapido Booking | Happy Riding!
    </div>

</div>

</body>
</html>
