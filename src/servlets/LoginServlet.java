package servlets;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.sql.SQLException;

import dao.UserDAO;
import models.User;
import utils.PasswordUtil;

@WebServlet("/login") 
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = null;
        try {
        UserDAO userDAO = new UserDAO();
        user = userDAO.getUserByEmail(email);
        } catch(SQLException e) {
            e.printStackTrace();
            response.sendError( HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Something went wrong. Please try again.");
            return;
        }
        if (user == null) {
            response.sendRedirect("login.jsp?error=emailNotFound");
            return;
        }
        boolean passwordCorrect;

        try {
            passwordCorrect = PasswordUtil.verifyPassword(password, user.getPasswordHash());
        } catch(IllegalStateException e) {
            e.printStackTrace();
            response.sendError(

                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,

                "Something went wrong. Please try again."

            );
            return;
        }
        if(!passwordCorrect) {
            response.sendRedirect("login.jsp?error=wrongPassword");
            return;
        }
HttpSession session = request.getSession();

session.setAttribute("userId", user.getId());
session.setAttribute("userRole", user.getRole());
session.setAttribute("role", user.getRole());

session.setAttribute("name", user.getFullName());
session.setAttribute("email", user.getEmail());

        if(user.getRole().equals("student")) {
            response.sendRedirect("student/dashboard");
        }
        if(user.getRole().equals("librarian")) {
            response.sendRedirect("librarian/dashboard.jsp");
        }

    }
}
