// CancelReservationServlet.java
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CancelReservationServlet")
public class CancelReservationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String reservationIdStr = request.getParameter("reservationId");
        if (reservationIdStr != null && !reservationIdStr.isEmpty()) {
            int reservationId = Integer.parseInt(reservationIdStr);
            if (AddReservationServlet.cancelReservation(reservationId)) {
                request.setAttribute("message", "Reservation ID " + reservationId + " cancelled.");
            } else {
                request.setAttribute("error", "Could not find reservation with ID " + reservationId + " to cancel.");
            }
        } else {
            request.setAttribute("error", "Reservation ID is required to cancel.");
        }

        request.getRequestDispatcher("manage_reservations.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}