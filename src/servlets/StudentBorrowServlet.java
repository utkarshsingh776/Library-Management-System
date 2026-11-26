package servlets;

import dao.BorrowDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/student/borrow-book")
public class StudentBorrowServlet extends HttpServlet {

    private BorrowDAO borrowDAO;

    @Override
    public void init() {
        borrowDAO = new BorrowDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendError(
                HttpServletResponse.SC_UNAUTHORIZED,
                "Please log in first."
            );
            return;
        }

        if (!"student".equals(session.getAttribute("userRole"))) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Only students can request books."
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String bookIdParam = request.getParameter("bookId");

        if (bookIdParam == null) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Missing book ID."
            );
            return;
        }

        int bookId;

        try {
            bookId = Integer.parseInt(bookIdParam);

            if (bookId <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid book ID."
            );
            return;
        }

        boolean success = borrowDAO.requestBorrow(userId, bookId);

        if (success) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("success");
        } else {
            response.sendError(
                HttpServletResponse.SC_CONFLICT,
                "Request could not be created. You may already have this book requested or issued."
            );
        }
    }
}