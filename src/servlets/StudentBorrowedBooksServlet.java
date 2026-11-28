package servlets;

import dao.BorrowDAO;
import models.BorrowRecord;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/student/borrowed-books")
public class StudentBorrowedBooksServlet extends HttpServlet {

    private BorrowDAO borrowDAO;

    @Override
    public void init() {
        borrowDAO = new BorrowDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<BorrowRecord> borrowedRecords =
                borrowDAO.getStudentBorrowRecords(userId);

        request.setAttribute("borrowedRecords", borrowedRecords);

        request.setAttribute("activePage", "borrowed-books");

        request.setAttribute(
            "contentPage",
            "/student/pages/borrowed-books-content.jsp"
        );

        request.getRequestDispatcher("/student/dashboard.jsp")
                .forward(request, response);
    }
}