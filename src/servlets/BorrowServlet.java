package servlets;

import dao.BorrowDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import models.BorrowRecord;

import java.io.IOException;
import java.util.List;

@WebServlet("/librarian/borrow-requests")
public class BorrowServlet extends HttpServlet {

    private BorrowDAO borrowDAO;

    @Override
    public void init() {
        borrowDAO = new BorrowDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                        HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("========== BORROW SERVLET HIT ==========");

        List<BorrowRecord> requests = borrowDAO.getPendingRequests();

        System.out.println("Requests found: " + requests.size());

        request.setAttribute("requests", requests);

        request.setAttribute(
            "activePage", "borrow-requests"
        );

        request.setAttribute(
            "contentPage",
            "/librarian/pages/borrow-requests-content.jsp"
        );

        request.getRequestDispatcher(
            "/librarian/borrow-requests.jsp"
        ).forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String requestIdParam = request.getParameter("requestId");

        try {

            int requestId = Integer.parseInt(requestIdParam);

            boolean success = false;

            if ("approve".equals(action)) {

                success = borrowDAO.approveRequest(requestId);

            } else if ("reject".equals(action)) {

                success = borrowDAO.rejectRequest(requestId);

            } else {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid action"
                );
                return;
            }

            if (success) {

                response.sendRedirect(
                    request.getContextPath() + "/librarian/borrow-requests"
                );

            } else {

                response.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Request could not be processed. It may already be handled or no copies are available."
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid request ID"
            );
        }
    }
}