
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Rapido - Book Your Ride</title>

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

        .booking-container {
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
            font-size: 30px;
            font-weight: 800;
        }

        .header p {
            margin-top: 8px;
            font-size: 14px;
        }

        .booking-form {
            padding: 28px;
        }

        .booking-form h2 {
            font-size: 21px;
            margin-bottom: 22px;
            color: #222;
        }

        .form-group {
            margin-bottom: 18px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-size: 14px;
            font-weight: bold;
            color: #444;
        }

        .form-group input {
            width: 100%;
            padding: 13px;
            border: 1px solid #ddd;
            border-radius: 8px;
            font-size: 14px;
            outline: none;
        }

        .form-group input:focus {
            border-color: #ffcc00;
            box-shadow: 0 0 4px rgba(255,204,0,0.4);
        }

        .book-btn {
            width: 100%;
            padding: 15px;
            background: #ffcc00;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            color: #111;
            margin-top: 8px;
        }

        .book-btn:hover {
            background: #edbd00;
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

    <div class="booking-container">

        <div class="header">
            <h1> RAPIDO </h1>
            <p>Your ride, your way!</p>
        </div>

        <div class="booking-form">

            <h2>Book Your Ride</h2>

            <form action="booking/book" method="post">

                <div class="form-group">
                    <label>Customer Name</label>
                    <input type="text" name="customerName"
                           placeholder="Enter your name" required>
                </div>

                <div class="form-group">
                    <label>Pickup Location</label>
                    <input type="text" name="pickupLocation"
                           placeholder="Enter pickup location" required>
                </div>

                <div class="form-group">
                    <label>Drop Location</label>
                    <input type="text" name="dropLocation"
                           placeholder="Enter destination" required>
                </div>

                <div class="form-group">
                    <label>Vehicle Type</label>
                    <input type="text" name="vehicleType"
                           placeholder="Bike / Auto / Cab" required>
                </div>

                <div class="form-group">
                    <label>Estimated Fare (₹)</label>
                    <input type="number" name="estimatedFare"
                           placeholder="Enter estimated fare"
                           min="0" step="0.01" required>
                </div>

                <button type="submit" class="book-btn">
                    BOOK RIDE
                </button>

            </form>

        </div>

        <div class="footer">
            © 2026 Rapido Booking | Happy Riding!
        </div>

    </div>

</body>
</html>
