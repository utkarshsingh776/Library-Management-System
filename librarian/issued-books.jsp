<%
    request.setAttribute("activePage", "issued-books");
    request.setAttribute(
        "contentPage",
        "/librarian/pages/issued-books-content.jsp"
    );
%>

<jsp:include page="components/layout.jsp" />