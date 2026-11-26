<div class="borrowed-book-item">

    <div class="borrowed-book-cover">
        <img
            src="<%= request.getParameter("cover") != null
                && !request.getParameter("cover").isEmpty()
                ? request.getParameter("cover")
                : request.getContextPath() + "/assets/default-book.png" %>"
            alt="Book Cover">
    </div>

    <div class="borrowed-book-info">

        <h3 class="borrowed-book-title">
            <%= request.getParameter("title") %>
        </h3>

        <p class="borrowed-book-author">
            <%= request.getParameter("author") %>
        </p>

        <div class="borrowed-book-dates">
            <span>Issued: <%= request.getParameter("issued") %></span>
            <span>Return: <%= request.getParameter("due") %></span>
        </div>

    </div>

    <div class="borrowed-book-status">
        <span class="status-pill <%= request.getParameter("statusClass") %>">
            <%= request.getParameter("status") %>
        </span>
    </div>

</div>