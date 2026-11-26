document.addEventListener("DOMContentLoaded", function () {

    const modal = document.getElementById("bookModal");
    const form = document.getElementById("bookForm");

    if (!modal || !form) return;

    const addButton = document.querySelector(".add-book-button");
    const cancelButton = document.getElementById("cancelBookModal");

    const bookId = document.getElementById("bookId");
    const bookAction = document.getElementById("bookAction");

    const bookTitle = document.getElementById("bookTitle");
    const bookAuthor = document.getElementById("bookAuthor");
    const bookCategory = document.getElementById("bookCategory");
    const bookCopies = document.getElementById("bookCopies");

    const coverInput = document.getElementById("bookCover");
    const coverPreview = document.getElementById("coverPreview");

    const increaseButton = document.getElementById("increaseCopies");
    const decreaseButton = document.getElementById("decreaseCopies");

    const defaultCover = "https://placehold.co/180x240";

    function openModal() {
        modal.classList.add("active");
    }

    function closeModal() {

        modal.classList.remove("active");

        form.reset();

        bookId.value = "";
        bookAction.value = "add";

        bookCopies.value = 1;

        coverInput.value = "";

        coverPreview.src = defaultCover;
    }

    addButton.addEventListener("click", function () {

        form.reset();

        bookId.value = "";
        bookAction.value = "add";

        bookCopies.value = 1;

        coverInput.value = "";

        coverPreview.src = defaultCover;

        openModal();

    });

    cancelButton.addEventListener("click", closeModal);

    modal.addEventListener("click", function (event) {

        if (event.target === modal) {
            closeModal();
        }

    });

    document.addEventListener("keydown", function (event) {

        if (event.key === "Escape" && modal.classList.contains("active")) {
            closeModal();
        }

    });

    increaseButton.addEventListener("click", function () {

        let currentValue = Number(bookCopies.value) || 1;

        bookCopies.value = currentValue + 1;

    });

    decreaseButton.addEventListener("click", function () {

        let currentValue = Number(bookCopies.value) || 1;

        if (currentValue > 1) {
            bookCopies.value = currentValue - 1;
        }

    });

    coverInput.addEventListener("change", function () {

        const file = coverInput.files[0];

        if (file) {

            if (!["image/jpeg", "image/png", "image/webp"].includes(file.type)) {

                alert("Please select a JPG, PNG or WebP image.");

                coverInput.value = "";

                return;
            }

            const imageURL = URL.createObjectURL(file);

            coverPreview.src = imageURL;

        }

    });

    document.querySelectorAll(".edit-book-button").forEach(function (button) {

        button.addEventListener("click", function () {

            bookId.value = button.dataset.id;

            bookTitle.value = button.dataset.title;

            bookAuthor.value = button.dataset.author;

            bookCategory.value = button.dataset.category;

            bookCopies.value = button.dataset.copies;

            coverPreview.src = button.dataset.cover;

            coverInput.value = "";

            bookAction.value = "edit";

            openModal();

        });

    });

    form.addEventListener("submit", function (event) {
        
        if (bookAction.value === "add" && !coverInput.files.length) {

            event.preventDefault();

            alert("Please select a book cover.");

            return;
        }

    });

});