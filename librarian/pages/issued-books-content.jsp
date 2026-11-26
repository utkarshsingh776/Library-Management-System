<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.temporal.ChronoUnit" %>
<%@ page import="models.BorrowRecord" %>

<div class="issued-page">

    <div class="issued-books-container">

        <%
            List<BorrowRecord> issuedBooks =
                (List<BorrowRecord>) request.getAttribute("issuedBooks");

            DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            DateTimeFormatter displayFormat =
                DateTimeFormatter.ofPattern("dd MMM yyyy");

            if (issuedBooks != null && !issuedBooks.isEmpty()) {

                for (BorrowRecord record : issuedBooks) {

                    LocalDateTime issuedDate =
                        LocalDateTime.parse(record.getIssuedAt(), inputFormat);

                    LocalDateTime dueDate =
                        LocalDateTime.parse(record.getDueDate(), inputFormat);

                    long daysLeft = ChronoUnit.DAYS.between(
                        LocalDateTime.now(), dueDate
                    );

                    String status;
                    String statusClass;

                    if (daysLeft < 0) {
                        status = "Overdue";
                        statusClass = "status-overdue";
                    } else if (daysLeft <= 3) {
                        status = daysLeft + " days left";
                        statusClass = "status-warning";
                    } else {
                        status = daysLeft + " days left";
                        statusClass = "status-safe";
                    }
        %>

            <jsp:include page="/librarian/components/issued-book-item.jsp">

                <jsp:param name="id" value="<%= record.getBookId() %>"/>
                <jsp:param name="requestId" value="<%= record.getRequestId() %>"/>
                <jsp:param name="title" value="<%= record.getBookTitle() %>"/>
                <jsp:param name="author" value="<%= record.getBookAuthor() %>"/>
                <jsp:param name="cover" value='<%= record.getCoverImage() != null ? record.getCoverImage() : "" %>'/>
                <jsp:param name="issued" value="<%= issuedDate.format(displayFormat) %>"/>
                <jsp:param name="due" value="<%= dueDate.format(displayFormat) %>"/>
                <jsp:param name="status" value="<%= status %>"/>
                <jsp:param name="statusClass" value="<%= statusClass %>"/>
                <jsp:param name="student" value="<%= record.getStudentName() %>"/>
                <jsp:param name="studentId" value="<%= record.getUserId() %>"/>
                <jsp:param name="studentMail" value="<%= record.getStudentEmail() %>"/>

            </jsp:include>

        <%
                }

            } else {
        %>

            <div class="empty-state">
                <h3>No books currently issued</h3>
                <p>There are currently no books borrowed by students.</p>
            </div>

        <%
            }
        %>

    </div>

</div>