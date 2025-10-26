package web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.BatchDao;
import model.Batch;

/**
 * Servlet implementation class BatchController
 */
@WebServlet("/BatchController") // This annotation maps the servlet to the URL pattern "/BatchController"
public class BatchController extends HttpServlet {  // serialVersionUID is not required but recommended for Serializable classes
    private final BatchDao dao = new BatchDao(); // Create an instance of BatchDao to interact with the database

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) // Handle GET requests to this servlet
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try { // Check the action parameter to determine what to do
            if ("edit".equals(action)) { // If the action is "edit", retrieve the batch ID from the request
                int bid = Integer.parseInt(req.getParameter("bid")); // Parse the batch ID from the request parameter
                req.setAttribute("b", dao.findById(bid)); // Use the dao to find the batch by ID and set it as a request attribute
                req.getRequestDispatcher("/WEB-INF/Views/update-batch.jsp").forward(req, resp); // Forward the request to the JSP page for editing the batch
            } else if ("delete".equals(action)) { // If the action is "delete", retrieve the batch ID from the request
                int bid = Integer.parseInt(req.getParameter("bid")); // Parse the batch ID from the request parameter
                dao.delete(bid); // Use the dao to delete the batch by ID
                resp.sendRedirect("BatchController"); // Redirect back to the batch list after deletion
            } else { // If the action is not specified, list all batches
                req.setAttribute("batches", dao.findAll()); // Use the dao to find all batches and set the list as a request attribute
                req.getRequestDispatcher("/WEB-INF/Views/batches.jsp").forward(req, resp); // Forward the request to the JSP page to display the list of batches
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) // Handle POST requests to this servlet, typically for adding or updating batches
            throws ServletException, IOException {
        String action = req.getParameter("action"); // "add" or "update"
        try { // Check the action parameter to determine whether to add or update a batch
            if ("update".equals(action)) { // If the action is "update", retrieve the batch ID from the request
                Batch b = new Batch( // Create a new Batch object with the data from the request
                    Integer.parseInt(req.getParameter("bid")), // Parse the batch ID from the request parameter
                    req.getParameter("name"),
                    req.getParameter("startTime"),
                    req.getParameter("endTime"),
                    Integer.parseInt(req.getParameter("capacity")));
                dao.update(b);
                resp.sendRedirect("BatchController"); // Redirect back to the batch list after updating
            } else { // If the action is not "update", it is assumed to be "add"
                Batch b = new Batch( // Create a new Batch object without the bid, used when creating a new batch
                    req.getParameter("name"), 
                    req.getParameter("startTime"),
                    req.getParameter("endTime"),
                    Integer.parseInt(req.getParameter("capacity")));
                dao.insert(b); // Use the dao to insert the new batch into the database
                req.setAttribute("msg", "Batch added successfully!"); // Set a success message as a request attribute
                req.getRequestDispatcher("/WEB-INF/Views/message.jsp").forward(req, resp); // Forward the request to a JSP page to display the success message
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

}
