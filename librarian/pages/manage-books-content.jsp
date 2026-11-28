<%@ page import="java.util.List" %>
<%@ page import="models.Book" %>

<%!
    private String escapeHtml(String value) {
        if (value == null) return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    List<Book> books = (List<Book>) request.getAttribute("books");

    String search = request.getParameter("search");

    if (books == null) {
        books = new java.util.ArrayList<>();
    }
%>

<div class="manage-books-page">

    <div class="manage-books-toolbar">

        <form class="book-search"
              action="<%= request.getContextPath() %>/librarian/books"
              method="GET">

            <input
                type="text"
                name="search"
                placeholder="Search books by title or author..."
                value="<%= escapeHtml(search) %>"
            >

            <button type="submit" aria-label="Search">

                <svg xmlns="http://www.w3.org/2000/svg"
                    width="20"
                    height="20"
                    viewBox="0 0 24 24"
                    fill="none"
                    stroke="currentColor"
                    stroke-width="2"
                    stroke-linecap="round"
                    stroke-linejoin="round">

                    <circle cx="11" cy="11" r="8"/>
                    <path d="m21 21-4.35-4.35"/>

                </svg>

            </button>

        </form>

        <button class="add-book-button"
                type="button"
                aria-label="Add Book">

            <svg xmlns="http://www.w3.org/2000/svg"
                width="22"
                height="22"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                stroke-width="2"
                stroke-linecap="round"
                stroke-linejoin="round">

                <path d="M12 5v14"/>
                <path d="M5 12h14"/>

            </svg>

        </button>

    </div>

    <div class="book-inventory">

        <table class="book-table">

            <thead>
                <tr>
                    <th>Book ID</th>
                    <th>Book</th>
                    <th>Author</th>
                    <th>Category</th>
                    <th>Total Copies</th>
                    <th>Available</th>
                    <th>Actions</th>
                </tr>
            </thead>


            <tbody>

                <% if (books.isEmpty()) { %>

                    <tr>
                        <td colspan="7" style="text-align:center; padding:30px;">
                            No books found.
                        </td>
                    </tr>

                <% } else { %>

                    <% for (Book book : books) {

                        String cover = book.getCoverImage();

                        if (cover == null || cover.isBlank()) {
                            cover = "https://placehold.co/50x70";
                        } else if (cover.startsWith("/")) {
                            cover = request.getContextPath() + cover;
                        }

                        String bookCode = String.format("BK%03d", book.getId());

                    %>

                    <tr>

                        <td><%= bookCode %></td>

                        <td>

                            <div class="inventory-book">

                                <img
                                    src="<%= escapeHtml(cover) %>"
                                    alt="Book Cover"
                                >

                                <span>
                                    <%= escapeHtml(book.getTitle()) %>
                                </span>

                            </div>

                        </td>

                        <td class="book-author-cell">
                            <%= escapeHtml(book.getAuthor()) %>
                        </td>
                            
                        <td>
                            <%= escapeHtml(book.getCategoryName()) %>
                        </td>

                        <td>
                            <%= book.getTotalCopies() %>
                        </td>

                        <td>
                            <%= book.getAvailableCopies() %>
                        </td>

                        <td>

                            <div class="book-actions">

                                <button
                                    type="button"
                                    class="edit-book-button"
                                    aria-label="Edit Book"

                                    data-id="<%= book.getId() %>"
                                    data-title="<%= escapeHtml(book.getTitle()) %>"
                                    data-author="<%= escapeHtml(book.getAuthor()) %>"
                                    data-category="<%= book.getCategoryId() %>"
                                    data-copies="<%= book.getTotalCopies() %>"
                                    data-cover="<%= escapeHtml(cover) %>"
                                >

                                    <svg xmlns="http://www.w3.org/2000/svg"
                                        width="18"
                                        height="18"
                                        viewBox="0 0 24 24"
                                        fill="none"
                                        stroke="currentColor"
                                        stroke-width="2"
                                        stroke-linecap="round"
                                        stroke-linejoin="round">

                                        <path d="M12 20h9"/>
                                        <path d="M16.5 3.5a2.12 2.12 0 0 1 3 3L8 18l-4 1 1-4Z"/>

                                    </svg>

                                </button>


                                <form
                                    action="<%= request.getContextPath() %>/librarian/books"
                                    method="POST"
                                    class="delete-book-form"
                                    onsubmit="return confirm('Are you sure you want to delete this book?');"
                                >

                                    <input type="hidden" name="action" value="delete">

                                    <input
                                        type="hidden"
                                        name="bookId"
                                        value="<%= book.getId() %>"
                                    >

                                    <button
                                        type="submit"
                                        class="delete-book-button"
                                        aria-label="Delete Book"
                                    >

                                        <svg xmlns="http://www.w3.org/2000/svg"
                                            width="18"
                                            height="18"
                                            viewBox="0 0 24 24"
                                            fill="none"
                                            stroke="currentColor"
                                            stroke-width="2"
                                            stroke-linecap="round"
                                            stroke-linejoin="round">

                                            <path d="M3 6h18"/>
                                            <path d="M8 6V4h8v2"/>
                                            <path d="m19 6-1 14H6L5 6"/>
                                            <path d="M10 11v5"/>
                                            <path d="M14 11v5"/>

                                        </svg>

                                    </button>

                                </form>

                            </div>

                        </td>

                    </tr>

                    <% } %>

                <% } %>

            </tbody>

        </table>
        <colgroup>
            <col style="width: 8%;">
            <col style="width: 25%;">
            <col style="width: 19%;">
            <col style="width: 20%;">
            <col style="width: 9%;">
            <col style="width: 9%;">
            <col style="width: 10%;">
        </colgroup>

    </div>

</div>


<jsp:include page="/librarian/components/book-form-modal.jsp" />