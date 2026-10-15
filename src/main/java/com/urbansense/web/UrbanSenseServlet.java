package com.urbansense.web;

import com.urbansense.dao.ComplaintDAO;
import com.urbansense.model.Complaint;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Set;

@WebServlet(urlPatterns = {"/complaints"})
public class UrbanSenseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ComplaintDAO dao = new ComplaintDAO();
    private static final Set<String> ALLOWED_STATUSES = Set.of("Pending", "In Progress", "Resolved");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("complaints", dao.findAll());
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
        } catch (SQLException ex) {
            throw new ServletException("Unable to load complaints. Check MySQL configuration and database schema.", ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try {
            if ("create".equals(action)) {
                String title = trim(request.getParameter("title"));
                String category = trim(request.getParameter("category"));
                String description = trim(request.getParameter("description"));
                String location = trim(request.getParameter("location"));

                if (title.isEmpty() || category.isEmpty() || description.isEmpty() || location.isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "All complaint fields are required.");
                    return;
                }
                if (title.length() > 120 || category.length() > 60 || location.length() > 180) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "One or more fields exceed the allowed length.");
                    return;
                }
                dao.create(new Complaint(title, category, description, location));
            } else if ("status".equals(action)) {
                int id;
                try {
                    id = Integer.parseInt(request.getParameter("id"));
                } catch (NumberFormatException ex) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid complaint ID.");
                    return;
                }
                String status = trim(request.getParameter("status"));
                if (!ALLOWED_STATUSES.contains(status)) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid status.");
                    return;
                }
                dao.updateStatus(id, status);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action.");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/complaints");
        } catch (SQLException ex) {
            throw new ServletException("Database operation failed. Verify MySQL is running and credentials are configured.", ex);
        }
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
