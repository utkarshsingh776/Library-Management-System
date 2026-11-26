package servlets;

import dao.BookDAO;
import dao.SavedBookDAO;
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

@WebServlet("/student/dashboard")
public class StudentDashboardServlet extends HttpServlet {

    private BookDAO bookDAO;
    private SavedBookDAO savedBookDAO;
    private BorrowDAO borrowDAO;

    @Override
    public void init() {
        bookDAO = new BookDAO();
        savedBookDAO = new SavedBookDAO();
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

        List<Book> books = bookDAO.getAllBooks();
        request.setAttribute("books", books);

        Set<Integer> savedBookIds = savedBookDAO.getSavedBookIds(userId);
        request.setAttribute("savedBookIds", savedBookIds);

        Set<Integer> requestedBookIds = borrowDAO.getRequestedBookIds(userId);
        request.setAttribute("requestedBookIds", requestedBookIds);

        request.setAttribute("activePage", "dashboard");
        request.setAttribute("contentPage", "/student/pages/home-content.jsp");

        request.getRequestDispatcher("/student/dashboard.jsp")
                .forward(request, response);
    }
}