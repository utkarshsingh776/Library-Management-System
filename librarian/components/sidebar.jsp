<nav class="sidebar-nav">
    <a href="<%= request.getContextPath() %>/librarian/dashboard" class="nav-link ${requestScope.activePage == 'dashboard' ? 'active' : ''}">
        <svg xmlns="http://www.w3.org/2000/svg"
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            stroke-width="2"
            stroke-linecap="round"
            stroke-linejoin="round">

            <rect width="7" height="9" x="3" y="3" rx="1"/>
            <rect width="7" height="5" x="14" y="3" rx="1"/>
            <rect width="7" height="9" x="14" y="12" rx="1"/>
            <rect width="7" height="5" x="3" y="16" rx="1"/>

        </svg>
        <span>Dashboard</span>
    </a>
    <a href="<%= request.getContextPath() %>/librarian/books" class="nav-link ${requestScope.activePage == 'manage-books' ? 'active' : ''}">
        <svg xmlns="http://www.w3.org/2000/svg"
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            stroke-width="2"
            stroke-linecap="round"
            stroke-linejoin="round">

            <path d="m16 6 4 14"/>
            <path d="M12 6v14"/>
            <path d="M8 8v12"/>
            <path d="M4 4v16"/>

        </svg>
        <span>Manage books</span>
    </a>
    <a href="<%= request.getContextPath() %>/librarian/borrow-requests" class="nav-link ${requestScope.activePage == 'borrow-requests' ? 'active' : ''}">
        <svg xmlns="http://www.w3.org/2000/svg"
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            stroke-width="2"
            stroke-linecap="round"
            stroke-linejoin="round">

            <path d="M12 13V7"/>
            <path d="M4 19.5v-15A2.5 2.5 0 0 1 6.5 2H19a1 1 0 0 1 1 1v18a1 1 0 0 1-1 1H6.5a1 1 0 0 1 0-5H20"/>
            <path d="m9 10 3-3 3 3"/>

        </svg>
        <span>Borrow requests</span>
    </a>
    <a href="<%= request.getContextPath() %>/librarian/issued-books"
    class="nav-link ${requestScope.activePage == 'issued-books' ? 'active' : ''}">
        <svg xmlns="http://www.w3.org/2000/svg"
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            stroke-width="2"
            stroke-linecap="round"
            stroke-linejoin="round">

            <rect width="8" height="4" x="8" y="2" rx="1" ry="1"/>
            <path d="M16 4h2a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2h2"/>
            <path d="M12 11h4"/>
            <path d="M12 16h4"/>
            <path d="M8 11h.01"/>
            <path d="M8 16h.01"/>

        </svg>
        <span>Issued books</span>
    </a>
</nav>
<div class="sidebar-footer">
    Library Management System
</div>