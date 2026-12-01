
<!DOCTYPE html>
<html>
<head>
    <title>Zepto Order Status</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background: #f5f0ff;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background: white;
            width: 380px;
            padding: 35px;
            border-radius: 18px;
            box-shadow: 0 5px 25px rgba(0,0,0,0.1);
            text-align: center;
        }

        .logo {
            color: #5c168c;
            font-size: 34px;
            font-weight: bold;
            margin-bottom: 8px;
        }

        .tagline {
            color: #777;
            font-size: 14px;
            margin-bottom: 25px;
        }

        h2 {
            color: #333;
            margin-bottom: 25px;
        }

        input[type="text"] {
            width: 90%;
            padding: 13px;
            border: 1px solid #ddd;
            border-radius: 8px;
            font-size: 15px;
            outline: none;
            margin-bottom: 20px;
        }

        input[type="text"]:focus {
            border-color: #6c1a9b;
        }

        input[type="submit"] {
            width: 100%;
            padding: 13px;
            background: #6c1a9b;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background: #4e1075;
        }

        .footer {
            margin-top: 25px;
            font-size: 12px;
            color: #999;
        }
    </style>
</head>

<body>

    <div class="container">

        <div class="logo">zepto</div>
        <div class="tagline">Groceries delivered at lightning speed!</div>

        <h2>Track Your Order 📦</h2>

        <form action="orderStatus" method="get">

            <input type="text"
                   name="orderID"
                   placeholder="Enter your Order ID"
                   required>

            <input type="submit" value="Check Order Status">

        </form>

        <div class="footer">
            Thank you for shopping with Zepto!
        </div>

    </div>

</body>
</html>
