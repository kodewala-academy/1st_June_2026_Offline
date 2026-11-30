
<!DOCTYPE html>
<html>
<head>
    <title>IRCTC - Train Ticket Booking</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f2f5fa;
        }

        .header {
            background: #153e75;
            color: white;
            padding: 20px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .header h1 {
            font-size: 26px;
        }

        .header p {
            font-size: 13px;
            margin-top: 5px;
        }

        .container {
            width: 650px;
            margin: 50px auto;
            background: white;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.12);
            overflow: hidden;
        }

        .form-title {
            background: #f58220;
            color: white;
            padding: 18px;
            text-align: center;
            font-size: 22px;
            font-weight: bold;
        }

        form {
            padding: 30px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #333;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 15px;
        }

        input:focus {
            outline: none;
            border-color: #153e75;
        }

        .book-btn {
            width: 100%;
            padding: 14px;
            background: #153e75;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 17px;
            font-weight: bold;
            cursor: pointer;
        }

        .book-btn:hover {
            background: #f58220;
        }

        .footer {
            text-align: center;
            padding: 15px;
            color: #777;
            font-size: 13px;
        }
    </style>
</head>

<body>

    <div class="header">
        <div>
            <h1>🚆 IRCTC</h1>
            <p>Indian Railway Catering and Tourism Corporation</p>
        </div>
        <h3>Train Ticket Booking</h3>
    </div>

    <div class="container">

        <div class="form-title">
            Book Your Train Ticket
        </div>

        <form action="bookTicket" method="post">

            <div class="form-group">
                <label>From Station</label>
                <input type="text" name="from"
                       placeholder="Enter departure station" required>
            </div>

            <div class="form-group">
                <label>To Station</label>
                <input type="text" name="to"
                       placeholder="Enter destination station" required>
            </div>

            <div class="form-group">
                <label>Passenger Name</label>
                <input type="text" name="paxName"
                       placeholder="Enter passenger name" required>
            </div>

            <div class="form-group">
                <label>Date Of Journey</label>
                <input type="date" name="dob" required>
            </div>

            <div class="form-group">
                <label>Train Name</label>
                <input type="text" name="trainName"
                       placeholder="Enter train name" required>
            </div>

            <button type="submit" class="book-btn">
                Book Ticket
            </button>

        </form>

        <div class="footer">
            © 2026 IRCTC - Train Reservation System
        </div>

    </div>

</body>
</html>
