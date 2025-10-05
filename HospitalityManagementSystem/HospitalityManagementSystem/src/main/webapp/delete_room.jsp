<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String loggedInUser = (String) session.getAttribute("loggedInUser");
    if (loggedInUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String roomIdToDelete = request.getParameter("roomId");
    if (roomIdToDelete == null || roomIdToDelete.isEmpty()) {
        response.sendRedirect("ViewRoomsServlet?error=Room ID not provided for deletion.");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Confirm Delete Room</title>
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
            text-align: center;
        }

        h1 {
            color: #dc3545;
            margin-bottom: 20px;
        }

        p {
            margin-bottom: 20px;
            color: #555;
        }

        .actions {
            margin-top: 20px;
        }

        button, a {
            padding: 10px 15px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 16px;
            cursor: pointer;
            transition: background-color 0.3s ease;
            margin: 0 10px;
        }

        button.delete {
            background-color: #dc3545;
            color: #fff;
            border: none;
        }

        button.delete:hover {
            background-color: #c82333;
        }

        a.cancel {
            background-color: #6c757d;
            color: #fff;
        }

        a.cancel:hover {
            background-color: #5a6268;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Confirm Delete Room</h1>
        <p>Are you sure you want to delete room with ID: <%= roomIdToDelete %>?</p>

        <div class="actions">
            <form action="DeleteRoomServlet" method="post" style="display: inline;">
                <input type="hidden" name="roomId" value="<%= roomIdToDelete %>">
                <button type="submit" class="delete">Delete</button>
            </form>
            <a href="ViewRoomsServlet" class="cancel">Cancel</a>
        </div>
    </div>
</body>
</html>