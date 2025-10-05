import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/DeleteRoomServlet")
public class DeleteRoomServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String roomIdStr = request.getParameter("roomId");
        if (roomIdStr != null && !roomIdStr.isEmpty()) {
            try {
                int roomId = Integer.parseInt(roomIdStr);
                if (AddRoomServlet.deleteRoom(roomId)) {
                    request.setAttribute("message", "Room with ID " + roomId + " deleted successfully.");
                } else {
                    request.setAttribute("error", "Could not find room with ID " + roomId + " to delete.");
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid Room ID format.");
            }
        } else {
            request.setAttribute("error", "Room ID not provided for deletion.");
        }

        response.sendRedirect("ViewRoomsServlet");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response); // For simplicity, handle deletion on GET or POST
    }
}