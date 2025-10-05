import com.example.hospitality.Reservation;
//ViewReservationsServlet.java
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ViewReservationsServlet")
public class ViewReservationsServlet extends HttpServlet {
 private static final long serialVersionUID = 1L;

 protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
     HttpSession session = request.getSession(false);
     if (session == null || session.getAttribute("loggedInUser") == null) {
         response.sendRedirect("login.jsp");
         return;
     }

     List<Reservation> reservations = AddReservationServlet.getAllReservations();
     request.setAttribute("reservations", reservations);
     request.getRequestDispatcher("view_reservations.jsp").forward(request, response);
 }

 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
     doGet(request, response);
 }
}