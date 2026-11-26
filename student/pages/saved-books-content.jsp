<%@ page import="java.util.List" %>
<%@ page import="models.Book" %>
<%@ page import="java.util.Set" %>

<div class="saved-books-page">

    <h1>Saved Books</h1>

    <div class="book-grid">

        <%
            List<Book> books = (List<Book>) request.getAttribute("savedBooks");

            Set<Integer> requestedBookIds =
                (Set<Integer>) request.getAttribute("requestedBookIds");

            if (books != null && !books.isEmpty()) {

                for (Book book : books) {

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

                <jsp:param name="saved" value="true"/>

                <jsp:param name="requested"
                    value="<%= requested %>"/>

            </jsp:include>

        <%
                }

            } else {
        %>

            <div class="empty-state">
                <h2>No saved books yet</h2>
                <p>Books you bookmark will appear here.</p>
            </div>

        <%
            }
        %>

    </div>

</div>