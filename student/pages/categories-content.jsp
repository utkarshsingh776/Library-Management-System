<%@ page import="java.util.List" %>
<%@ page import="models.Category" %>

<div class="categories-page">

    <h1>Categories</h1>

    <div class="category-grid">

        <%
            List<Category> categories =
                (List<Category>) request.getAttribute("categories");

            if (categories != null && !categories.isEmpty()) {

                for (Category category : categories) {
        %>

            <jsp:include page="../components/category-card.jsp">

                <jsp:param name="id"
                    value="<%= category.getId() %>"/>

                <jsp:param name="title"
                    value="<%= category.getName() %>"/>

                <jsp:param name="count"
                    value="<%= category.getBookCount() %>"/>

                <jsp:param name="color" value="default"/>

                <jsp:param name="image" value='<%= request.getContextPath() + "/assets/categories/category-" + category.getId() + ".png" %>'/>

            </jsp:include>

        <%
                }

            } else {
        %>

            <div class="empty-state">
                <h2>No categories found</h2>
                <p>Categories will appear here once available.</p>
            </div>

        <%
            }
        %>

    </div>

</div>