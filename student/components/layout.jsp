<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Library | LMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/student/components/components.css">
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Inter, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
            background-color: #f5f6f8;
        }

        .dashboard {
            display: grid;
            grid-template-columns: 240px 1fr;
            grid-template-rows: 76px 1fr;
            height: 100vh;
        }

        .branding {
            grid-column: 1;
            grid-row: 1;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 10px 16px;
            border-right: 1px solid #d2d2d2;
            border-bottom: 1px solid #d2d2d2;
        }

        .branding a {
            display: flex;
            align-items: center;
            justify-content: center;
            width: 100%;
        }

        .branding img {
            display: block;
            width: 100%;
            max-width: 210px;
            height: auto;
            object-fit: contain;
        }

        .topbar {
            grid-column: 2;
            grid-row: 1;
            display: flex;
            align-items: center;
            padding: 0 30px;
            border-bottom: 1px solid #d2d2d2;
            position: relative;
            z-index: 10;
        }

        .topbar-content {
            display: flex;
            align-items: center;
            justify-content: space-between;
            width: 100%;
        }

        .content {
            grid-column: 2;
            grid-row: 2;
            min-width: 0;
            overflow-y: auto;
            padding: 30px;
        }

        .search-container {
            display: flex;
            align-items: center;
            gap: 12px;
            width: 420px;
            padding: 0 16px;
            height: 42px;
            border: 1px solid #e5e5e5;
            border-radius: 30px;
            background-color: #fff;
        }

        .search-container svg {
            flex-shrink: 0;
            color: #777;
        }

        .search-container input {
            flex: 1;
            min-width: 0;
            border: none;
            outline: none;
            background: transparent;
            font-size: 14px;
            color: #333;
        }

        .search-container input::placeholder {
            color: #999;
        }

        .search-container:focus-within {
            border-color: black;
        }


        .profile-container {
            position: relative;
            margin-left: auto;
        }

        .profile-button {
            display: flex;
            align-items: center;
            gap: 10px;
            padding: 6px 14px 6px 8px;
            border: 1px solid #e5e5e5;
            border-radius: 30px;
            background-color: #fff;
            color: #333;
            font-size: 14px;
            cursor: pointer;
        }

        .profile-button:hover {
            background-color: #fafafa;
        }

        .profile-dropdown {
            position: absolute;
            top: calc(100% + 10px);
            right: 0;
            width: 230px;
            padding: 16px;
            background-color: #fff;
            border: 1px solid #dedede;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
            z-index: 100;
        }

        .profile-dropdown[hidden] {
            display: none !important;
        }

        .profile-dropdown p {
            margin: 0;
            font-size: 14px;
            color: #555;
            overflow-wrap: anywhere;
        }

        .profile-dropdown hr {
            border: none;
            border-top: 1px solid #e5e5e5;
            margin: 14px 0;
        }

        .profile-dropdown a {
            display: block;
            color: #d33;
            text-decoration: none;
            font-size: 14px;
            padding: 6px 0;
            cursor: pointer;
        }

        .profile-dropdown a:hover {
            color: #a11;
        }

        .profile-icon {
            display: flex;
            align-items: center;
            justify-content: center;
            width: 34px;
            height: 34px;
            border-radius: 50%;
            background-color: #f1f1f1;
            color: #333;
        }

        .profile-dropdown form {
            margin: 0;
        }

        .profile-dropdown button {
            display: block;
            width: 100%;
            padding: 8px 0;
            border: none;
            background: transparent;
            color: #d33;
            font-family: inherit;
            font-size: 14px;
            font-weight: 500;
            text-align: left;
            cursor: pointer;
        }

        .profile-dropdown button:hover {
            color: #a11;
        }

        .sidebar {
            grid-column: 1;
            grid-row: 2;
            display: flex;
            flex-direction: column;
            border-right: 1px solid #d2d2d2;
            min-height: 0;
        }

        .sidebar-nav {
            display: flex;
            flex-direction: column;
            gap: 8px;
            padding: 24px 14px;
        }

        .nav-link {
            display: flex;
            align-items: center;
            gap: 14px;
            padding: 14px 12px;
            border-radius: 9px;
            text-decoration: none;
            color: black;
            font-size: 16px;
            font-weight: 500;
            transition: background-color 0.2s ease;
        }

        .nav-link svg {
            width: 23px;
            height: 23px;
            flex-shrink: 0;
            stroke: currentColor;
        }

        .nav-link:hover {
            background-color: #eaecef;
        }

        .nav-link.active {
            color: white;
            background-color: black;
            font-weight: 600;
        }

        .sidebar-footer {
            margin-top: auto;
            width: 100%;
            padding: 18px 12px;
            text-align: center;
            color: #999;
            font-size: 12px;
            font-weight: 400;
        }
    </style>
</head>
<body>
    <div class="dashboard">

        <div class="branding">
            <a href="dashboard.jsp">
                <img src="${pageContext.request.contextPath}/assets/lms-logo.png" alt="LMS">
            </a>
        </div>

        <header class="topbar">
            <%@ include file="topbar.jsp" %>
        </header>

        <aside class="sidebar">
            <%@ include file="sidebar.jsp" %>
        </aside>

        <main class="content">
            <jsp:include page="${requestScope.contentPage}" />
        </main>

    </div>
    <script src="${pageContext.request.contextPath}/student/components/components.js"></script>

</body>
</html>