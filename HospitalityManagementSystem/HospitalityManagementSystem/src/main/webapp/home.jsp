<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Check if the user is logged in
    String loggedInUser = (String) session.getAttribute("loggedInUser");
    if (loggedInUser == null) {
        response.sendRedirect("login.jsp"); // Redirect to login if not logged in
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hospitality Management</title>
    <style>
        body {
            font-family: sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }

        .container {
            background-color: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        h1 {
            color: #333;
            margin-bottom: 20px;
            text-align: center;
        }

        p {
            color: #666;
            margin-bottom: 15px;
            text-align: center;
        }

        h2 {
            color: #333;
            margin-top: 25px;
            margin-bottom: 15px;
        }

        ul {
            list-style: none;
            padding: 0;
        }

        li {
            margin-bottom: 10px;
        }

        li a {
            display: block;
            padding: 10px 15px;
            background-color: #007bff;
            color: #fff;
            text-decoration: none;
            border-radius: 4px;
            transition: background-color 0.3s ease;
            text-align: center;
        }

        li a:hover {
            background-color: #0056b3;
        }

        .logout-link {
            display: block;
            margin-top: 20px;
            text-align: center;
        }

        .logout-link a {
            color: #dc3545;
            text-decoration: none;
            font-weight: bold;
        }

        .logout-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome, <%= loggedInUser %>!</h1>
        <p>This is your Hospitality Management System.</p>

        <h2>Available Actions:</h2>
        <ul>
            <li><a href="ReservationServlet">Manage Reservations</a></li>
            <li><a href="RoomServlet">Manage Rooms</a></li>
            <li><a href="GuestServlet">Manage Guests</a></li>
            <li><a href="ReportServlet">Generate Reports</a></li>
        </ul>

        <div class="logout-link">
            <a href="LogoutServlet">Logout</a>
        </div>
    </div>
</body>
</html>