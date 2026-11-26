package servlets;

import dao.BorrowDAO;
import models.BorrowRecord;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/librarian/issued-books")
public class IssuedBooksServlet extends HttpServlet {

    private BorrowDAO borrowDAO;

    @Override
    public void init() {
        borrowDAO = new BorrowDAO();
    }

@Override
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    System.out.println("========== ISSUED SERVLET REACHED ==========");

    List<BorrowRecord> issuedBooks = borrowDAO.getIssuedBooks();

    System.out.println("Issued books found: " + issuedBooks.size());

    for (BorrowRecord book : issuedBooks) {
        System.out.println(
            book.getRequestId() + " | " +
            book.getBookTitle() + " | " +
            book.getStudentName()
        );
    }

    request.setAttribute("issuedBooks", issuedBooks);
    request.setAttribute("activePage", "issued-books");
    request.setAttribute(
        "contentPage",
        "/librarian/pages/issued-books-content.jsp"
    );

    request.getRequestDispatcher(
        "/librarian/issued-books.jsp"
    ).forward(request, response);
}

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String requestIdParam = request.getParameter("requestId");

        if (!"return".equals(action) || requestIdParam == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int requestId = Integer.parseInt(requestIdParam);

            boolean success = borrowDAO.returnBook(requestId);

            if (success) {
                response.sendRedirect(
                    request.getContextPath() + "/librarian/issued-books"
                );
            } else {
                response.sendError(HttpServletResponse.SC_CONFLICT);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}