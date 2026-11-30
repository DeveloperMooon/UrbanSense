package com.urbansense.web;

import com.urbansense.dao.ComplaintDAO;
import com.urbansense.model.Complaint;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.util.UUID;

@WebServlet(urlPatterns = {"/complaints"})
public class UrbanSenseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String CSRF_TOKEN_ATTRIBUTE = "csrfToken";
    private static final String SUCCESS_MESSAGE_ATTRIBUTE = "successMessage";
    private final ComplaintDAO dao = new ComplaintDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("complaints", dao.findAll());
            request.setAttribute(CSRF_TOKEN_ATTRIBUTE, createCsrfToken(request));
            request.setAttribute(SUCCESS_MESSAGE_ATTRIBUTE,
                    request.getSession(true).getAttribute(SUCCESS_MESSAGE_ATTRIBUTE));
            request.getSession().removeAttribute(SUCCESS_MESSAGE_ATTRIBUTE);
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
        } catch (SQLException ex) {
            throw new ServletException("Unable to load complaints. Check MySQL configuration and database schema.", ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (!hasValidCsrfToken(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "The form session has expired. Refresh the page and try again.");
            return;
        }
        String action = request.getParameter("action");

        try {
            if ("create".equals(action)) {
                Complaint complaint = ComplaintValidator.newComplaint(
                        request.getParameter("title"), request.getParameter("category"),
                        request.getParameter("description"), request.getParameter("location"));
                dao.create(complaint);
                setSuccessMessage(request, "Complaint submitted successfully.");
            } else if ("status".equals(action)) {
                int id = ComplaintValidator.complaintId(request.getParameter("id"));
                String status = ComplaintValidator.status(request.getParameter("status"));
                if (!dao.updateStatus(id, status)) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Complaint not found.");
                    return;
                }
                setSuccessMessage(request, "Complaint status updated successfully.");
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action.");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/complaints");
        } catch (IllegalArgumentException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, ex.getMessage());
        } catch (SQLException ex) {
            throw new ServletException("Database operation failed. Verify MySQL is running and credentials are configured.", ex);
        }
    }

    private static String createCsrfToken(HttpServletRequest request) {
        String token = UUID.randomUUID().toString();
        request.getSession(true).setAttribute(CSRF_TOKEN_ATTRIBUTE, token);
        return token;
    }

    private static boolean hasValidCsrfToken(HttpServletRequest request) {
        Object expectedToken = request.getSession(false) == null
                ? null : request.getSession(false).getAttribute(CSRF_TOKEN_ATTRIBUTE);
        String submittedToken = request.getParameter(CSRF_TOKEN_ATTRIBUTE);
        return expectedToken instanceof String expected && submittedToken != null
                && MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8),
                submittedToken.getBytes(StandardCharsets.UTF_8));
    }

    private static void setSuccessMessage(HttpServletRequest request, String message) {
        request.getSession(true).setAttribute(SUCCESS_MESSAGE_ATTRIBUTE, message);
    }
}
