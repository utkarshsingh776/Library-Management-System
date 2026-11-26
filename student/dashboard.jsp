<%
    if (request.getAttribute("activePage") == null) {
        request.setAttribute("activePage", "dashboard");
    }

    if (request.getAttribute("contentPage") == null) {
        request.setAttribute("contentPage", "/student/pages/home-content.jsp");
    }
%>

<jsp:include page="components/layout.jsp" />