package servlets;

import dao.DashboardDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/librarian/dashboard")
public class LibrarianDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        DashboardDAO dashboardDAO = new DashboardDAO();

        request.setAttribute("totalBooks", dashboardDAO.getTotalBooks());
        request.setAttribute("availableBooks", dashboardDAO.getAvailableBooks());
        request.setAttribute("issuedBooks", dashboardDAO.getIssuedBooks());
        request.setAttribute("pendingRequests", dashboardDAO.getPendingRequests());

        request.setAttribute("activePage", "dashboard");
        request.setAttribute("contentPage", "/librarian/pages/dashboard-content.jsp");

        request.getRequestDispatcher("/librarian/dashboard.jsp")
               .forward(request, response);
    }
}