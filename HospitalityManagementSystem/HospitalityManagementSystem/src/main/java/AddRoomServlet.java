import com.example.hospitality.Room;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddRoomServlet")
public class AddRoomServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static List<Room> rooms = new ArrayList<>();
    private static AtomicInteger roomIdCounter = new AtomicInteger(1);

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String roomNumber = request.getParameter("roomNumber");
        String roomType = request.getParameter("roomType");
        String capacityStr = request.getParameter("capacity");
        String priceStr = request.getParameter("price");

        try {
            int capacity = Integer.parseInt(capacityStr);
            double price = Double.parseDouble(priceStr);

            Room newRoom = new Room();
            newRoom.setRoomId(roomIdCounter.getAndIncrement());
            newRoom.setRoomNumber(roomNumber);
            newRoom.setRoomType(roomType);
            newRoom.setCapacity(capacity);
            newRoom.setPrice(price);

            rooms.add(newRoom);
            request.setAttribute("message", "Room added successfully (in-memory)!");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid capacity or price.");
        }

        request.getRequestDispatcher("manage_rooms.jsp").forward(request, response);
    }

    public static List<Room> getAllRooms() {
        return rooms;
    }

    public static Room getRoomById(int id) {
        for (Room room : rooms) {
            if (room.getRoomId() == id) {
                return room;
            }
        }
        return null;
    }

    public static Room getRoomByNumber(String number) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equals(number)) {
                return room;
            }
        }
        return null;
    }

    public static boolean deleteRoom(int id) {
        return rooms.removeIf(room -> room.getRoomId() == id);
    }

    public static boolean updateRoom(Room updatedRoom) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getRoomId() == updatedRoom.getRoomId()) {
                rooms.set(i, updatedRoom);
                return true;
            }
        }
        return false;
    }
}