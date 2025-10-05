<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String loggedInUser = (String) session.getAttribute("loggedInUser");
    if (loggedInUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Guests</title>
    <style>
        body {
            font-family: sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
            display: flex;
            flex-direction: column;
            align-items: center;
        }

        h1 {
            color: #333;
            margin-bottom: 20px;
        }

        p {
            color: #666;
            margin-bottom: 15px;
        }

        a {
            color: #007bff;
            text-decoration: none;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
        }

        ul {
            list-style: none;
            padding: 0;
            margin-bottom: 20px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            padding: 20px;
            width: 400px;
        }

        li {
            margin-bottom: 10px;
        }

        li a {
            display: block;
            padding: 10px 15px;
            background-color: #e9ecef;
            color: #333;
            border-radius: 5px;
            transition: background-color 0.3s ease;
        }

        li a:hover {
            background-color: #d1d1d1;
            text-decoration: none;
        }
    </style>
</head>
<body>
    <h1>Manage Guests</h1>
    <p><a href="home.jsp">Back to Home</a></p>

    <h2>Available Actions:</h2>
    <ul>
        <li><a href="#">Register New Guest</a></li>
        <li><a href="#">View All Guests</a></li>
        <li><a href="#">Edit Guest Details</a></li>
        <li><a href="#">Delete Guest</a></li>
    </ul>
</body>
</html>