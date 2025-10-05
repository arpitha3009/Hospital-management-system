import com.example.hospitality.Reservation;
// AddReservationServlet.java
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

@WebServlet("/AddReservationServlet")
public class AddReservationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static List<Reservation> reservations = new ArrayList<>();
    private static AtomicInteger reservationIdCounter = new AtomicInteger(1);

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String guestName = request.getParameter("guestName");
        String roomNumber = request.getParameter("roomNumber");
        String checkInDate = request.getParameter("checkInDate");
        String checkOutDate = request.getParameter("checkOutDate");

        Reservation newReservation = new Reservation();
        newReservation.setReservationId(reservationIdCounter.getAndIncrement());
        newReservation.setGuestName(guestName);
        newReservation.setRoomNumber(roomNumber);
        newReservation.setCheckInDate(checkInDate);
        newReservation.setCheckOutDate(checkOutDate);

        reservations.add(newReservation);
        request.setAttribute("message", "Reservation added successfully (in-memory)!");

        request.getRequestDispatcher("manage_reservations.jsp").forward(request, response);
    }

    public static List<Reservation> getAllReservations() {
        return reservations;
    }

    public static Reservation getReservationById(int id) {
        for (Reservation res : reservations) {
            if (res.getReservationId() == id) {
                return res;
            }
        }
        return null;
    }

    public static boolean cancelReservation(int id) {
        return reservations.removeIf(res -> res.getReservationId() == id);
    }

    public static boolean checkInReservation(int id) {
        Reservation reservation = getReservationById(id);
        if (reservation != null) {
            // Simulate adding a status to the bean if you want to track check-in/out
            // reservation.setStatus("Checked In");
            return true;
        }
        return false;
    }

    public static boolean checkOutReservation(int id) {
        Reservation reservation = getReservationById(id);
        if (reservation != null) {
            // Simulate adding a status to the bean
            // reservation.setStatus("Checked Out");
            return true;
        }
        return false;
    }
}