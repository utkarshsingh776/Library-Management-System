package servlets;

import dao.CategoryDAO;
import models.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/student/categories")
public class CategoriesServlet extends HttpServlet {

    private CategoryDAO categoryDAO;

    @Override
    public void init() {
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

        List<Category> categories = categoryDAO.getAllCategories();

        request.setAttribute("categories", categories);
        request.setAttribute("activePage", "categories");
        request.setAttribute(
            "contentPage",
            "/student/pages/categories-content.jsp"
        );

        request.getRequestDispatcher("/student/dashboard.jsp")
                .forward(request, response);
    }
}