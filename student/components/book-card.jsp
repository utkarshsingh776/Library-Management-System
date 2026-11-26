<div class="book-card">
<div class="book-cover">
    <img src="${param.cover}" alt="${param.title}" onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/default-book.png';">
</div>
<div class="book-info">
    <h3 class="book-title">${param.title}</h3>
    <p class="book-author">${param.author}</p>
</div>
<div class="book-categories">
    <span>${param.category1}</span>
</div>
<div class="book-actions">
    <button
        class="save-button ${param.saved eq 'true' ? 'is-saved' : ''}"
        type="button"
        data-book-id="${param.id}"
        data-save-url="${pageContext.request.contextPath}/student/save-book"
        aria-label="Save this book">
        <svg xmlns="http://www.w3.org/2000/svg"
            width="20" height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            stroke-width="2"
            stroke-linecap="round"
            stroke-linejoin="round">
            <path d="M17 3a2 2 0 0 1 2 2v15a1 1 0 0 1-1.496.868l-4.512-2.578a2 2 0 0 0-1.984 0l-4.512 2.578A1 1 0 0 1 5 20V5a2 2 0 0 1 2-2z"/>
        </svg>
    </button>
    <button
        class="borrow-button <%= "true".equals(request.getParameter("requested")) ? "is-borrowed" : "" %>"
        type="button"
        data-book-id="${param.id}"
        data-borrow-url="${pageContext.request.contextPath}/student/borrow-book"
        <%= "true".equals(request.getParameter("requested")) ? "disabled" : "" %>>
        <%= "true".equals(request.getParameter("requested")) ? "Requested" : "Borrow" %>
    </button>
</div>
</div>