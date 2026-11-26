package servlets;

import dao.SavedBookDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/student/save-book")
public class SaveBookServlet extends HttpServlet {

    private SavedBookDAO savedBookDAO;

    @Override
    public void init() {
        savedBookDAO = new SavedBookDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Please log in first.");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String bookIdParam = request.getParameter("bookId");
        String action = request.getParameter("action");

        if (bookIdParam == null || action == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Missing book ID or action.");
            return;
        }

        int bookId;

        try {
            bookId = Integer.parseInt(bookIdParam);

            if (bookId <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid book ID.");
            return;
        }

        boolean success;

        if ("save".equals(action)) {

            success = savedBookDAO.saveBook(userId, bookId);

        } else if ("remove".equals(action)) {

            success = savedBookDAO.removeSavedBook(userId, bookId);

        } else {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid action.");
            return;
        }

        if (success) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("success");
        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Could not update saved books.");
        }
    }
}