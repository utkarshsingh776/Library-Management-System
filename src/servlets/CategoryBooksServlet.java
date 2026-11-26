package servlets;

import dao.BookDAO;
import dao.CategoryDAO;
import models.Book;
import models.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/student/category-books")
public class CategoryBooksServlet extends HttpServlet {

    private BookDAO bookDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() {
        bookDAO = new BookDAO();
        categoryDAO = new CategoryDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String categoryIdParam = request.getParameter("id");

        try {

            int categoryId = Integer.parseInt(categoryIdParam);

            Category category = categoryDAO.getCategoryById(categoryId);

            if (category == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Category not found");
                return;
            }

            List<Book> books = bookDAO.getBooksByCategory(categoryId);

            request.setAttribute("category", category);
            request.setAttribute("books", books);
            request.setAttribute("activePage", "categories");
            request.setAttribute(
                "contentPage",
                "/student/pages/category-books-content.jsp"
            );

            request.getRequestDispatcher("/student/dashboard.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid category ID");
        }
    }
}