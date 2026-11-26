<a href="${pageContext.request.contextPath}/student/category-books?id=${param.id}"
   class="category-card category-${param.color}">

    <div class="category-info">

        <h3 class="category-name">
            ${param.title}
        </h3>

        <p class="category-count">
            ${param.count} books
        </p>

    </div>

    <div class="category-image">

        <img src="${param.image}"
             alt="${param.title}">

    </div>

</a>