<div class="issued-book-item">

    <div class="issued-book-cover">
        <%
            String cover = request.getParameter("cover");

            if (cover == null || cover.isBlank()) {
                cover = request.getContextPath() + "/assets/default-book.png";
            } else if (cover.startsWith("/")) {
                cover = request.getContextPath() + cover;
            }
        %>
        <img src="<%= cover %>" alt="Book Cover">
    </div>

    <div class="issued-book-info">

        <p class="issued-book-id">
            <span>Book Id: <%= request.getParameter("id") %></span>
        </p>

        <h3 class="issued-book-title">
            <%= request.getParameter("title") %>
        </h3>

        <p class="issued-book-author">
            <%= request.getParameter("author") %>
        </p>

        <div class="issued-book-dates">
            <span>Issued: <%= request.getParameter("issued") %></span>
            <span>Return: <%= request.getParameter("due") %></span>
        </div>

    </div>

    <div class="student-details">

        <p class="student-id">
            <span>Id: <%= request.getParameter("studentId") %></span>
        </p>

        <p class="student-name">
            <%= request.getParameter("student") %>
        </p>

        <p class="student-email">
            <%= request.getParameter("studentMail") %>
        </p>

    </div>

    <div class="issued-book-status">

        <span class="status-pill <%= request.getParameter("statusClass") %>">
            <%= request.getParameter("status") %>
        </span>

        <form action="<%= request.getContextPath() %>/librarian/issued-books"
              method="POST">

            <input type="hidden"
                   name="requestId"
                   value="<%= request.getParameter("requestId") %>">

            <input type="hidden"
                   name="action"
                   value="return">

            <button type="submit" class="return-book-button">
                Mark Returned
            </button>

        </form>

    </div>

</div>