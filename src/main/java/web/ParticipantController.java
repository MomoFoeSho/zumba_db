package web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ParticipantDao;
import model.Participant;

/**
 * Servlet implementation class ParticipantController
 */
@WebServlet("/ParticipantController") // This annotation maps the servlet to the URL pattern "/ParticipantController"
public class ParticipantController extends HttpServlet { // serialVersionUID is not required but recommended for Serializable classes
    private final ParticipantDao dao = new ParticipantDao(); // Create an instance of ParticipantDao to interact with the database

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)  // Handle GET requests to this servlet
            throws ServletException, IOException {
        String action = req.getParameter("action");  // Get the action parameter from the request, which can be "edit", "delete", or null for listing participants
        try {  // Check the action parameter to determine what to do
            if ("edit".equals(action)) { // If the action is "edit", retrieve the participant ID from the request
                int id = Integer.parseInt(req.getParameter("pid")); // Parse the participant ID from the request parameter
                req.setAttribute("p", dao.findById(id)); // Use the dao to find the participant by ID and set it as a request attribute
                req.getRequestDispatcher("/WEB-INF/Views/update-participant.jsp").forward(req, resp); // Forward the request to the JSP page for editing the participant
            } else if ("delete".equals(action)) { // If the action is "delete", retrieve the participant ID from the request
                int id = Integer.parseInt(req.getParameter("pid")); // Parse the participant ID from the request parameter
                dao.delete(id); // Use the dao to delete the participant by ID
                resp.sendRedirect("ParticipantController"); // back to list
            } else { // If the action is not specified, list all participants
                List<Participant> list = dao.findAll(); // Use the dao to find all participants
                req.setAttribute("participants", list); // Set the list of participants as a request attribute
                req.getRequestDispatcher("/WEB-INF/Views/participants.jsp").forward(req, resp); // Forward the request to the JSP page to display the list of participants
            }
        } catch (SQLException e) { // Handle any SQL exceptions that may occur during database operations
            throw new ServletException(e);
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) // Handle POST requests to this servlet, typically for adding or updating participants
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action"); // "add" or "update"
        try { // Check the action parameter to determine whether to add or update a participant
            if ("update".equals(action)) { // If the action is "update", retrieve the participant ID from the request
                int pid = Integer.parseInt(req.getParameter("pid")); // Parse the participant ID from the request parameter
                Integer bid = parseNullableInt(req.getParameter("bid")); // Parse the batch ID from the request parameter, allowing it to be null
                Participant p = new Participant(pid, // Create a new Participant object with the data from the request
                        req.getParameter("name"),
                        req.getParameter("phone"),
                        req.getParameter("email"),
                        bid);
                dao.update(p);
                resp.sendRedirect("ParticipantController"); // Redirect back to the participant list after updating
            } else {  // If the action is not "update", it is assumed to be "add"
                Integer bid = parseNullableInt(req.getParameter("bid")); // Parse the batch ID from the request parameter, allowing it to be null
                Participant p = new Participant( // Create a new Participant object with the data from the request
                        req.getParameter("name"),
                        req.getParameter("phone"),
                        req.getParameter("email"),
                        bid);
                dao.insert(p); // Use the dao to insert the new participant into the database
                // show message page
                req.setAttribute("msg", "Participant added successfully!");
                req.getRequestDispatcher("/WEB-INF/Views/message.jsp").forward(req, resp); // Forward the request to a message page to inform the user that the participant was added successfully
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private Integer parseNullableInt(String s) { // Helper method to parse a string into an Integer, returning null if the string is null or blank
        try { return (s == null || s.isBlank()) ? null : Integer.parseInt(s); } // If the string is null or blank, return null; otherwise, parse it as an Integer
        catch (NumberFormatException ex) { return null; } // If a NumberFormatException occurs, return null
    }
}
