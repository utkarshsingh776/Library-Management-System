<%@ page import="java.util.List" %>
<%@ page import="java.util.Set" %>
<%@ page import="models.Book" %>
<%@ page import="models.Category" %>

<div class="category-books-page">

    <%
        Category category = (Category) request.getAttribute("category");

        List<Book> books = (List<Book>) request.getAttribute("books");

        Set<Integer> savedBookIds =
            (Set<Integer>) request.getAttribute("savedBookIds");

        Set<Integer> requestedBookIds =
            (Set<Integer>) request.getAttribute("requestedBookIds");
    %>

    <a href="${pageContext.request.contextPath}/student/categories" class="back-button">
        <svg xmlns="http://www.w3.org/2000/svg"
            width="20" height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            stroke-width="2"
            stroke-linecap="round"
            stroke-linejoin="round">
            <path d="m15 18-6-6 6-6"/>
        </svg>
        <div class="page-heading">
            <h1><%= category.getName() %></h1>
        </div>
    </a>

    <p><%= category.getBookCount() %> books</p>

    <div class="book-grid">

        <%
            if (books != null && !books.isEmpty()) {

                for (Book book : books) {

                    boolean saved = savedBookIds != null
                        && savedBookIds.contains(book.getId());

                    boolean requested = requestedBookIds != null
                        && requestedBookIds.contains(book.getId());
        %>

            <jsp:include page="../components/book-card.jsp">

                <jsp:param name="id" value="<%= book.getId() %>"/>

                <jsp:param name="title" value="<%= book.getTitle() %>"/>

                <jsp:param name="author" value="<%= book.getAuthor() %>"/>

                <jsp:param name="cover"
                    value='<%= book.getCoverImage() != null ? book.getCoverImage() : "" %>'/>

                <jsp:param name="category1"
                    value="<%= book.getCategoryName() %>"/>

                <jsp:param name="saved" value="<%= saved %>"/>

                <jsp:param name="requested" value="<%= requested %>"/>

            </jsp:include>

        <%
                }

            } else {
        %>

            <div class="empty-state">
                <h2>No books found</h2>
                <p>There are currently no books in this category.</p>
            </div>

        <%
            }
        %>

    </div>

</div>