package servlets;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.sql.SQLException;

import utils.PasswordUtil;
import models.User;
import dao.UserDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String fullName = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (fullName == null || email == null || password == null ||
            fullName.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "All fields are required.");
            return;
        }
        if (!password.equals(confirmPassword)) {
            response.sendRedirect("register.jsp?error=passwordMismatch");
            return;
        }

        fullName = fullName.trim();
        email = email.trim();
        String passwordHash = PasswordUtil.hashPassword(password);

        User user = new User(
            0,
            fullName,
            email,
            passwordHash,
            "student",
            null
        );
        try {
        UserDAO userDAO = new UserDAO();
        boolean success = userDAO.registerUser(user);

        if(success) {
            HttpSession session = request.getSession();
            session.setAttribute("userId", user.getId());
            session.setAttribute("userRole", user.getRole());
            session.setAttribute("role", user.getRole());
            session.setAttribute("name", user.getFullName());
            session.setAttribute("email", user.getEmail());
            response.sendRedirect("student/dashboard");
        } else {
            response.sendRedirect("register.jsp");
        }
        } catch (SQLException e) {
            if(e.getMessage().contains("UNIQUE constraint failed")) {
                response.sendRedirect("register.jsp?error=emailExists");
            } else {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Registration failed. Please try again.");
            }
        }
    }
}