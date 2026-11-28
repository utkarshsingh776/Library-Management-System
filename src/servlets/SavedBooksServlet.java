package servlets;

import dao.BookDAO;
import dao.BorrowDAO;
import models.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import java.util.Set;

@WebServlet("/student/saved-books")
public class SavedBooksServlet extends HttpServlet {

    private BookDAO bookDAO;
    private BorrowDAO borrowDAO;

    @Override
    public void init() {
        bookDAO = new BookDAO();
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

        List<Book> savedBooks = bookDAO.getSavedBooks(userId);

        Set<Integer> requestedBookIds = borrowDAO.getRequestedBookIds(userId);

        request.setAttribute("savedBooks", savedBooks);
        request.setAttribute("requestedBookIds", requestedBookIds);

        request.setAttribute("activePage", "saved-books");
        request.setAttribute(
            "contentPage",
            "/student/pages/saved-books-content.jsp"
        );

        request.getRequestDispatcher("/student/dashboard.jsp")
                .forward(request, response);
    }
}