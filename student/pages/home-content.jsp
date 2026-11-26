<%@ page import="java.util.List" %>
<%@ page import="java.util.Set" %>
<%@ page import="models.Book" %>

<div class="home-page">

    <div class="book-grid">

        <%
            List<Book> books = (List<Book>) request.getAttribute("books");

            Set<Integer> savedBookIds =
                (Set<Integer>) request.getAttribute("savedBookIds");

            Set<Integer> requestedBookIds =
                (Set<Integer>) request.getAttribute("requestedBookIds");

            if (books != null && !books.isEmpty()) {

                for (Book book : books) {

                    boolean isSaved = savedBookIds != null
                            && savedBookIds.contains(book.getId());

                    boolean isRequested = requestedBookIds != null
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

                <jsp:param name="saved"
                    value="<%= isSaved %>"/>

                <jsp:param name="requested"
                    value="<%= isRequested %>"/>

            </jsp:include>

        <%
                }

            } else {
        %>

            <div class="empty-state">
                <h3>No books available</h3>
                <p>There are currently no books in the library.</p>
            </div>

        <%
            }
        %>

    </div>

</div>