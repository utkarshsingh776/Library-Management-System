package filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                        FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String contextPath = httpRequest.getContextPath();
        String path = httpRequest.getRequestURI().substring(contextPath.length());

        boolean isStudentPage = path.startsWith("/student/");
        boolean isLibrarianPage = path.startsWith("/librarian/");

        HttpSession session = httpRequest.getSession(false);

        boolean isLoggedIn = session != null &&
                session.getAttribute("userId") != null;

        if ((isStudentPage || isLibrarianPage) && !isLoggedIn) {
            httpResponse.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        if (isLoggedIn) {

            String userRole = (String) session.getAttribute("userRole");

            if (isStudentPage && !userRole.equals("student")) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied.");
                return;
            }

            if (isLibrarianPage && !userRole.equals("librarian")) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied.");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}