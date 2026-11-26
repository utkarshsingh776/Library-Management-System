<div class="modal-overlay" id="bookModal">

    <div class="book-modal">

        <div class="modal-header">
            <h2>Book Details</h2>
        </div>


        <form
            id="bookForm"
            class="book-form"
            action="<%= request.getContextPath() %>/librarian/books"
            method="POST"
            enctype="multipart/form-data"
        >

            <input type="hidden" id="bookId" name="bookId">

            <input type="hidden" id="bookAction" name="action" value="add">


            <div class="book-form-content">

                <div class="book-form-fields">

                    <div class="form-group">

                        <label for="bookTitle">Book Title</label>

                        <input
                            type="text"
                            id="bookTitle"
                            name="title"
                            placeholder="Enter book title"
                            required
                        >

                    </div>

                    <div class="form-group">

                        <label for="bookAuthor">Author</label>

                        <input
                            type="text"
                            id="bookAuthor"
                            name="author"
                            placeholder="Enter author name"
                            required
                        >

                    </div>

                    <div class="form-group">

                        <label for="bookCategory">Category</label>

                        <select id="bookCategory" name="categoryId" required>

                            <option value="" disabled selected>
                                Select category
                            </option>

                            <option value="1">Fiction & Novels</option>
                            <option value="2">Mystery & Thriller</option>
                            <option value="3">Fantasy & Science Fiction</option>
                            <option value="4">Romance</option>
                            <option value="5">History & Biography</option>
                            <option value="6">Philosophy & Psychology</option>
                            <option value="7">Business & Economics</option>
                            <option value="8">Science & Nature</option>
                            <option value="9">Technology & Computing</option>
                            <option value="10">Arts & Photography</option>
                            <option value="11">Self-Development</option>
                            <option value="12">Academic & Education</option>

                        </select>

                    </div>

                    <div class="form-group">

                        <label for="bookCopies">Number of Copies</label>

                        <div class="copies-control">

                            <button type="button" id="decreaseCopies">
                                -
                            </button>

                            <input
                                type="number"
                                id="bookCopies"
                                name="totalCopies"
                                value="1"
                                min="1"
                                required
                            >

                            <button type="button" id="increaseCopies">
                                +
                            </button>

                        </div>

                    </div>

                </div>

                <div class="book-cover-upload">

                    <label for="bookCover" class="cover-preview">

                        <img
                            id="coverPreview"
                            src="<%= request.getContextPath() %>/assets/default-book.png"
                            alt="Book Cover Preview"
                        >

                        <div class="cover-overlay">

                            <svg xmlns="http://www.w3.org/2000/svg"
                                width="24"
                                height="24"
                                viewBox="0 0 24 24"
                                fill="none"
                                stroke="currentColor"
                                stroke-width="2"
                                stroke-linecap="round"
                                stroke-linejoin="round">

                                <path d="M12 20h9"/>
                                <path d="M16.5 3.5a2.12 2.12 0 0 1 3 3L8 18l-4 1 1-4Z"/>

                            </svg>

                            <span>Change Cover</span>

                        </div>

                    </label>


                    <input
                        type="file"
                        id="bookCover"
                        name="coverImage"
                        accept="image/jpeg,image/png,image/webp"
                        hidden
                    >

                    <p class="cover-label">Book Cover</p>

                </div>

            </div>

            <div class="modal-footer">

                <button
                    type="button"
                    class="cancel-button"
                    id="cancelBookModal"
                >
                    Cancel
                </button>

                <button
                    type="submit"
                    class="save-book-button"
                >
                    Save
                </button>

            </div>

        </form>

    </div>

</div>