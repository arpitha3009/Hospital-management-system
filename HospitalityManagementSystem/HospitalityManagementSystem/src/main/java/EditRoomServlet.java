import com.example.hospitality.Room;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/EditRoomServlet")
public class EditRoomServlet extends HttpServlet {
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
                Room room = AddRoomServlet.getRoomById(roomId);
                if (room != null) {
                    request.setAttribute("roomToEdit", room);
                    request.getRequestDispatcher("edit_room.jsp").forward(request, response);
                } else {
                    request.setAttribute("error", "Room with ID " + roomId + " not found for editing.");
                    response.sendRedirect("ViewRoomsServlet");
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid Room ID format.");
                response.sendRedirect("ViewRoomsServlet");
            }
        } else {
            request.setAttribute("error", "Room ID not provided for editing.");
            response.sendRedirect("ViewRoomsServlet");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String roomIdStr = request.getParameter("roomId");
        String roomNumber = request.getParameter("roomNumber");
        String roomType = request.getParameter("roomType");
        String capacityStr = request.getParameter("capacity");
        String priceStr = request.getParameter("price");

        if (roomIdStr != null && !roomIdStr.isEmpty()) {
            try {
                int roomId = Integer.parseInt(roomIdStr);
                int capacity = Integer.parseInt(capacityStr);
                double price = Double.parseDouble(priceStr);

                Room updatedRoom = new Room();
                updatedRoom.setRoomId(roomId);
                updatedRoom.setRoomNumber(roomNumber);
                updatedRoom.setRoomType(roomType);
                updatedRoom.setCapacity(capacity);
                updatedRoom.setPrice(price);

                if (AddRoomServlet.updateRoom(updatedRoom)) {
                    request.setAttribute("message", "Room with ID " + roomId + " updated successfully.");
                } else {
                    request.setAttribute("error", "Could not update room with ID " + roomId + ".");
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid input format for capacity or price.");
            }
        } else {
            request.setAttribute("error", "Room ID not provided for updating.");
        }

        response.sendRedirect("ViewRoomsServlet");
    }
}