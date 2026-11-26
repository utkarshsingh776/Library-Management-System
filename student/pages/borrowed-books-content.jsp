<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.time.LocalDateTime" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.temporal.ChronoUnit" %>
<%@ page import="models.BorrowRecord" %>

<div class="borrowed-page">

    <div class="borrowed-books-container">

        <%
            List<BorrowRecord> records =
                (List<BorrowRecord>) request.getAttribute("borrowedRecords");

            DateTimeFormatter dbFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            DateTimeFormatter displayFormatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy");

            if (records != null && !records.isEmpty()) {

                for (BorrowRecord record : records) {

                    String status = record.getStatus();

                    String issuedDate = "Not issued";
                    String dueDate = "Not assigned";

                    String statusText = "";
                    String statusClass = "";

                    // Format issue date
                    if (record.getIssuedAt() != null) {
                        issuedDate = LocalDateTime.parse(
                            record.getIssuedAt().replace("T", " "),
                            dbFormatter
                        ).format(displayFormatter);
                    }

                    // Format due date and calculate remaining days
                    if ("pending".equals(status)) {

                        statusText = "Awaiting approval";
                        statusClass = "status-warning";

                    } else if ("issued".equals(status)
                            && record.getDueDate() != null) {

                        LocalDate due = LocalDateTime.parse(
                            record.getDueDate().replace("T", " "),
                            dbFormatter
                        ).toLocalDate();

                        dueDate = due.format(displayFormatter);

                        long daysLeft = ChronoUnit.DAYS.between(
                            LocalDate.now(), due
                        );

                        if (daysLeft < 0) {
                            statusText = Math.abs(daysLeft) + " days overdue";
                            statusClass = "status-overdue";

                        } else if (daysLeft <= 3) {
                            statusText = daysLeft + " days left";
                            statusClass = "status-warning";

                        } else {
                            statusText = daysLeft + " days left";
                            statusClass = "status-safe";
                        }

                    } else if ("returned".equals(status)) {

                        statusText = "Returned";
                        statusClass = "status-returned";

                        if (record.getDueDate() != null) {
                            dueDate = LocalDateTime.parse(
                                record.getDueDate().replace("T", " "),
                                dbFormatter
                            ).format(displayFormatter);
                        }
                    }
        %>

            <jsp:include page="/student/components/borrowed-book-item.jsp">

                <jsp:param name="id"
                    value="<%= record.getBookId() %>"/>

                <jsp:param name="title"
                    value="<%= record.getBookTitle() %>"/>

                <jsp:param name="author"
                    value="<%= record.getBookAuthor() %>"/>

                <jsp:param name="cover"
                    value='<%= record.getCoverImage() != null ? record.getCoverImage() : "" %>'/>

                <jsp:param name="issued"
                    value="<%= issuedDate %>"/>

                <jsp:param name="due"
                    value="<%= dueDate %>"/>

                <jsp:param name="status"
                    value="<%= statusText %>"/>

                <jsp:param name="statusClass"
                    value="<%= statusClass %>"/>

            </jsp:include>

        <%
                }

            } else {
        %>

            <div class="empty-state">
                <h2>No borrowed books yet</h2>
                <p>Your borrowing requests and book history will appear here.</p>
            </div>

        <%
            }
        %>

    </div>

</div>