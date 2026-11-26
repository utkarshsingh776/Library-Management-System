<div class="topbar-content">
    <form class="search-container" action="search" method="GET">

        <svg xmlns="http://www.w3.org/2000/svg"
             width="24" height="24"
             viewBox="0 0 24 24"
             fill="none"
             stroke="currentColor"
             stroke-width="2"
             stroke-linecap="round"
             stroke-linejoin="round">

            <path d="m21 21-4.34-4.34"/>
            <circle cx="11" cy="11" r="8"/>

        </svg>

        <input
            type="text"
            placeholder="Search books..."
            name="search"
            autocomplete="off">

    </form>

    <div class="profile-container" id="profileContainer">

        <button type="button"
                class="profile-button"
                id="profileButton"
                aria-expanded="false">

            <span class="profile-icon">
                <svg xmlns="http://www.w3.org/2000/svg"
                    width="24" height="24"
                    viewBox="0 0 24 24"
                    fill="none"
                    stroke="currentColor"
                    stroke-width="2"
                    stroke-linecap="round"
                    stroke-linejoin="round">

                    <path d="M17.925 20.056a6 6 0 0 0-11.851.001"/>
                    <circle cx="12" cy="11" r="4"/>
                    <circle cx="12" cy="12" r="10"/>

                </svg>
            </span>

            <span><%= session.getAttribute("name") %></span>

            <svg xmlns="http://www.w3.org/2000/svg"
                width="16" height="16"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                stroke-width="2"
                stroke-linecap="round"
                stroke-linejoin="round">

                <path d="m6 9 6 6 6-6"/>

            </svg>

        </button>

        <div class="profile-dropdown" id="profileDropdown" hidden>

            <p><%= session.getAttribute("email") %></p>

            <hr>

            <form action="<%= request.getContextPath() %>/logout"
                method="POST">

                <button type="submit">Sign out</button>

            </form>

        </div>

    </div>

    <script>
        const profileContainer = document.getElementById("profileContainer");
        const profileButton = document.getElementById("profileButton");
        const profileDropdown = document.getElementById("profileDropdown");

        profileButton.addEventListener("click", function () {

            const isOpen = !profileDropdown.hidden;

            profileDropdown.hidden = isOpen;
            profileButton.setAttribute("aria-expanded", !isOpen);

        });

        document.addEventListener("click", function (event) {

            if (!profileContainer.contains(event.target)) {

                profileDropdown.hidden = true;
                profileButton.setAttribute("aria-expanded", "false");

            }

        });
    </script>

</div>