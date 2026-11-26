<div class="borrow-request-item">
    <div class="borrow-request-cover">
        <img src="<%= request.getParameter("cover") %>" alt="Book Cover">
    </div>

    <div class="borrow-book-info">
        <p class="borrow-book-id">
            <span>Book Id: <%= request.getParameter("bookId") %></span>
        </p>

        <h3 class="borrow-book-title">
            <%= request.getParameter("title") %>
        </h3>

        <p class="borrow-book-author">
            <%= request.getParameter("author") %>
        </p>

        <div class="borrow-book-dates">
            <span>Requested: <%= request.getParameter("requested") %></span>
            <span>Due date: Assigned on approval</span>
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

    <div class="request-actions">

        <form action="<%= request.getContextPath() %>/librarian/borrow-requests"
              method="POST">

            <input type="hidden" name="requestId"
                   value="<%= request.getParameter("requestId") %>">

            <input type="hidden" name="action" value="approve">

            <button class="request-button approve-button" type="submit">
                <!-- Keep your existing approve SVG here -->
                Approve
            </button>
        </form>

        <form action="<%= request.getContextPath() %>/librarian/borrow-requests"
              method="POST">

            <input type="hidden" name="requestId"
                   value="<%= request.getParameter("requestId") %>">

            <input type="hidden" name="action" value="reject">

            <button class="request-button reject-button" type="submit">
                <!-- Keep your existing reject SVG here -->
                Reject
            </button>
        </form>

    </div>
</div>