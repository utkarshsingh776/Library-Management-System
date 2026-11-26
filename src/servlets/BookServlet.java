package servlets;

import dao.BookDAO;
import models.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

@WebServlet("/librarian/books")

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 6 * 1024 * 1024
)

public class BookServlet extends HttpServlet {

    private BookDAO bookDAO = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String search = request.getParameter("search");

        List<Book> books;

        if (search != null && !search.trim().isEmpty()) {

            books = bookDAO.searchBooks(search.trim());

        } else {

            books = bookDAO.getAllBooks();

        }

        request.setAttribute("books", books);

        request.getRequestDispatcher(
            "/librarian/manage-books.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if (action == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        switch (action) {

            case "add":
                addBook(request, response);
                break;

            case "edit":
                editBook(request, response);
                break;

            case "delete":
                deleteBook(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void addBook(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String title = request.getParameter("title");
            String author = request.getParameter("author");
            int categoryId = Integer.parseInt(
                request.getParameter("categoryId")
            );
            int totalCopies = Integer.parseInt(
                request.getParameter("totalCopies")
            );

            if (title == null || title.isBlank()
                    || author == null || author.isBlank()
                    || categoryId < 1 || totalCopies < 1) {

                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            String coverImage = uploadCover(request);

            Book book = new Book(
                0,
                title.trim(),
                author.trim(),
                categoryId,
                null,
                totalCopies,
                totalCopies,
                coverImage
            );

            boolean success = bookDAO.addBook(book);

            if (success) {

                response.sendRedirect(
                    request.getContextPath() + "/librarian/books"
                );

            } else {

                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Could not add book."
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        }
    }

    private void editBook(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int bookId = Integer.parseInt(
                request.getParameter("bookId")
            );

            String title = request.getParameter("title");
            String author = request.getParameter("author");

            int categoryId = Integer.parseInt(
                request.getParameter("categoryId")
            );

            int totalCopies = Integer.parseInt(
                request.getParameter("totalCopies")
            );

            if (title == null || title.isBlank()
                    || author == null || author.isBlank()
                    || categoryId < 1 || totalCopies < 1) {

                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            Book existingBook = null;

            for (Book b : bookDAO.getAllBooks()) {

                if (b.getId() == bookId) {
                    existingBook = b;
                    break;
                }
            }

            if (existingBook == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            String coverImage = existingBook.getCoverImage();

            String newCover = uploadCover(request);

            if (newCover != null) {
                coverImage = newCover;
            }

            Book book = new Book(
                bookId,
                title.trim(),
                author.trim(),
                categoryId,
                null,
                totalCopies,
                existingBook.getAvailableCopies(),
                coverImage
            );

            boolean success = bookDAO.updateBook(book);

            if (success) {

                response.sendRedirect(
                    request.getContextPath() + "/librarian/books"
                );

            } else {

                response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Could not update book."
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        }
    }

    private void deleteBook(HttpServletRequest request,
                            HttpServletResponse response)
            throws IOException {

        try {

            int bookId = Integer.parseInt(
                request.getParameter("bookId")
            );

            boolean success = bookDAO.deleteBook(bookId);

            if (success) {

                response.sendRedirect(
                    request.getContextPath() + "/librarian/books"
                );

            } else {

                response.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Book could not be deleted. It may have borrowing records."
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        }
    }

    private String uploadCover(HttpServletRequest request)
            throws IOException, ServletException {

        Part filePart = request.getPart("coverImage");

        if (filePart == null || filePart.getSize() == 0) {
            return null;
        }

        String contentType = filePart.getContentType();

        if (contentType == null ||
                !(contentType.equals("image/jpeg")
                || contentType.equals("image/png")
                || contentType.equals("image/webp"))) {

            throw new ServletException("Invalid image format.");
        }

        String extension;

        switch (contentType) {

            case "image/jpeg":
                extension = ".jpg";
                break;

            case "image/png":
                extension = ".png";
                break;

            case "image/webp":
                extension = ".webp";
                break;

            default:
                throw new ServletException("Unsupported image format.");
        }

        String fileName = UUID.randomUUID() + extension;

        String uploadPath = getServletContext().getRealPath(
            "/assets/book-covers"
        );

        if (uploadPath == null) {
            throw new IOException("Upload directory unavailable.");
        }

        Path directory = Path.of(uploadPath);

        Files.createDirectories(directory);

        Path destination = directory.resolve(fileName);

        try (var inputStream = filePart.getInputStream()) {

            Files.copy(inputStream, destination);
        }

        return "/assets/book-covers/" + fileName;
    }

}