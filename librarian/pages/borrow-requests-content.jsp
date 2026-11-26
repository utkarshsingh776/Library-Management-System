<%@ page import="java.util.List" %>
<%@ page import="models.BorrowRecord" %>

<div class="borrow-requests-page">

    <%
        List<BorrowRecord> requests =
            (List<BorrowRecord>) request.getAttribute("requests");

        if (requests != null && !requests.isEmpty()) {

            for (BorrowRecord record : requests) {
    %>

        <jsp:include page="/librarian/components/borrow-request-item.jsp">
            <jsp:param name="requestId" value="<%= record.getRequestId() %>"/>
            <jsp:param name="bookId" value="<%= record.getBookId() %>"/>
            <jsp:param name="title" value="<%= record.getBookTitle() %>"/>
            <jsp:param name="author" value="<%= record.getBookAuthor() %>"/>
            <jsp:param name="cover" value='<%= record.getCoverImage() != null ? record.getCoverImage() : "" %>'/>
            <jsp:param name="requested" value='<%= record.getRequestedAt() %>'/>
            <jsp:param name="studentId" value="<%= record.getUserId() %>"/>
            <jsp:param name="student" value="<%= record.getStudentName() %>"/>
            <jsp:param name="studentMail" value="<%= record.getStudentEmail() %>"/>
        </jsp:include>

    <%
            }

        } else {
    %>

        <div class="empty-state">
            <h3>No pending requests</h3>
            <p>There are currently no borrowing requests to review.</p>
        </div>

    <%
        }
    %>

</div>