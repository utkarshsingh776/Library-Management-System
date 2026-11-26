// Save and unsave books
document.addEventListener("click", async function (event) {

    const button = event.target.closest(".save-button");

    if (!button || button.disabled) return;

    const bookId = button.dataset.bookId;
    const saveUrl = button.dataset.saveUrl;

    const isSaved = button.classList.contains("is-saved");

    const action = isSaved ? "remove" : "save";

    button.disabled = true;

    try {

        const response = await fetch(saveUrl, {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: new URLSearchParams({
                bookId: bookId,
                action: action
            })
        });

        if (!response.ok) {
            throw new Error("Could not update saved book.");
        }

        button.classList.toggle("is-saved", !isSaved);

    } catch (error) {

        console.error(error);
        alert("Something went wrong. Please try again.");

    } finally {

        button.disabled = false;

    }
});

document.addEventListener("click", async function (event) {

    const button = event.target.closest(".borrow-button");

    if (!button || button.disabled) return;

    const bookId = button.dataset.bookId;
    const borrowUrl = button.dataset.borrowUrl;

    button.disabled = true;

    try {

        const response = await fetch(borrowUrl, {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: new URLSearchParams({
                bookId: bookId
            })
        });

        if (!response.ok) {
            const message = await response.text();
            throw new Error(message);
        }

        button.textContent = "Requested";
        button.classList.add("is-borrowed");

    } catch (error) {

        console.error(error);
        alert(error.message || "Could not submit borrowing request.");

    } finally {

        button.disabled = false;

    }
});