<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.example.hospitality.Room" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    String loggedInUser = (String) session.getAttribute("loggedInUser");
    if (loggedInUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String roomIdParam = request.getParameter("roomId");
    int roomIdToEdit = -1;
    Room roomToEdit = null; // Initialize roomToEdit to null

    if (roomIdParam != null && !roomIdParam.isEmpty()) {
        try {
            roomIdToEdit = Integer.parseInt(roomIdParam);
            // Fetch the room data based on the ID (in-memory for now)
            
        } catch (NumberFormatException e) {
       response.sendRedirect("ViewRoomServlet?error=Invalid Room ID format.");
       return;
    }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Room Details</title>
    <style>
        body {
            font-family: sans-serif;
            background-color: #f4f4f4;
            margin: 20px;
        }

        .container {
            background-color: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            width: 400px;
            margin: 30px auto;
        }

        h1 {
            color: #333;
            margin-bottom: 20px;
            text-align: center;
        }

        p a {
            color: #007bff;
            text-decoration: none;
            font-weight: bold;
        }

        p a:hover {
            text-decoration: underline;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }

        input[type="text"],
        input[type="number"] {
            width: calc(100% - 12px);
            padding: 8px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }

        input[type="submit"] {
            background-color: #ffc107; /* Yellow/Amber */
            color: #333;
            padding: 10px 15px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #e0a800;
        }

        .error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 5px;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Edit Room Details</h1>
        <p><a href="manage_rooms.jsp">Back to Manage Rooms</a></p>

        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <c:if test="${not empty roomToEdit}">
            <form action="EditRoomServlet" method="post">
                <input type="hidden" name="roomId" value="${roomToEdit.roomId}">

                <label for="roomNumber">Room Number:</label>
                <input type="text" id="roomNumber" name="roomNumber" value="${roomToEdit.roomNumber}" required><br><br>

                <label for="roomType">Room Type:</label>
                <input type="text" id="roomType" name="roomType" value="${roomToEdit.roomType}" required><br><br>

                <label for="capacity">Capacity:</label>
                <input type="number" id="capacity" name="capacity" min="1" value="${roomToEdit.capacity}" required><br><br>

                <label for="price">Price per Night:</label>
                <input type="number" id="price" name="price" min="0" step="0.01" value="${roomToEdit.price}" required><br><br>

                <input type="submit" value="Update Room">
            </form>
        </c:if>
    </div>
</body>
</html>