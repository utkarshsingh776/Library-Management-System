package dao;

import models.Book;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = """
            SELECT
                b.id,
                b.title,
                b.author,
                b.category_id,
                c.name AS category_name,
                b.total_copies,
                b.total_copies - COUNT(br.id) AS available_copies,
                b.cover_image
            FROM books b
            JOIN categories c ON b.category_id = c.id
            LEFT JOIN borrow_records br
                ON b.id = br.book_id AND br.status = 'issued'
            GROUP BY b.id
            ORDER BY b.id DESC
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Book book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getInt("category_id"),
                    rs.getString("category_name"),
                    rs.getInt("total_copies"),
                    rs.getInt("available_copies"),
                    rs.getString("cover_image")
                );

                books.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    public List<Book> searchBooks(String search) {

        List<Book> books = new ArrayList<>();

        String sql = """
            SELECT
                b.id,
                b.title,
                b.author,
                b.category_id,
                c.name AS category_name,
                b.total_copies,
                b.total_copies - COUNT(br.id) AS available_copies,
                b.cover_image
            FROM books b
            JOIN categories c ON b.category_id = c.id
            LEFT JOIN borrow_records br
                ON b.id = br.book_id AND br.status = 'issued'
            WHERE b.title LIKE ? OR b.author LIKE ?
            GROUP BY b.id
            ORDER BY b.id DESC
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + search + "%");
            pstmt.setString(2, "%" + search + "%");

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getString("cover_image")
                    );

                    books.add(book);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    public boolean addBook(Book book) {

        String sql = """
            INSERT INTO books
            (title, author, category_id, total_copies, cover_image)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getCategoryId());
            pstmt.setInt(4, book.getTotalCopies());
            pstmt.setString(5, book.getCoverImage());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateBook(Book book) {

        String sql = """
            UPDATE books
            SET title = ?,
                author = ?,
                category_id = ?,
                total_copies = ?,
                cover_image = ?
            WHERE id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getCategoryId());
            pstmt.setInt(4, book.getTotalCopies());
            pstmt.setString(5, book.getCoverImage());
            pstmt.setInt(6, book.getId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteBook(int bookId) {

        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public List<Book> getSavedBooks(int userId) {

        List<Book> books = new ArrayList<>();

        String sql = """
            SELECT
                b.id,
                b.title,
                b.author,
                b.category_id,
                c.name AS category_name,
                b.total_copies,
                b.total_copies - COUNT(br.id) AS available_copies,
                b.cover_image

            FROM saved_books sb

            JOIN books b ON sb.book_id = b.id
            JOIN categories c ON b.category_id = c.id

            LEFT JOIN borrow_records br
                ON b.id = br.book_id AND br.status = 'issued'

            WHERE sb.user_id = ?

            GROUP BY b.id

            ORDER BY sb.saved_at DESC
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getString("cover_image")
                    );

                    books.add(book);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    public List<Book> getBooksByCategory(int categoryId) {

        List<Book> books = new ArrayList<>();

        String sql = """
            SELECT
                b.id,
                b.title,
                b.author,
                b.category_id,
                c.name AS category_name,
                b.total_copies,
                b.total_copies - COUNT(br.id) AS available_copies,
                b.cover_image

            FROM books b

            JOIN categories c ON b.category_id = c.id

            LEFT JOIN borrow_records br
                ON b.id = br.book_id AND br.status = 'issued'

            WHERE b.category_id = ?

            GROUP BY b.id

            ORDER BY b.id DESC
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, categoryId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getString("cover_image")
                    );

                    books.add(book);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }
}