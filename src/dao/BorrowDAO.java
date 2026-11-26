package dao;

import models.BorrowRecord;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {
    public List<BorrowRecord> getPendingRequests() {

        List<BorrowRecord> requests = new ArrayList<>();

        String sql = """
            SELECT
                br.id AS request_id,
                br.user_id,
                u.full_name,
                u.email,
                br.book_id,
                b.title,
                b.author,
                b.cover_image,
                br.requested_at,
                br.issued_at,
                br.due_date,
                br.returned_at,
                br.status

            FROM borrow_records br

            JOIN users u ON br.user_id = u.id
            JOIN books b ON br.book_id = b.id

            WHERE br.status = 'pending'
            AND u.role = 'student'

            ORDER BY br.requested_at ASC
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                BorrowRecord record = new BorrowRecord(
                    rs.getInt("request_id"),
                    rs.getInt("user_id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("cover_image"),
                    rs.getString("requested_at"),
                    rs.getString("issued_at"),
                    rs.getString("due_date"),
                    rs.getString("returned_at"),
                    rs.getString("status")
                );

                requests.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requests;
    }

    public boolean approveRequest(int requestId) {

        String checkSql = """
            SELECT br.book_id, br.status, b.total_copies,
                   (
                       SELECT COUNT(*)
                       FROM borrow_records active
                       WHERE active.book_id = br.book_id
                       AND active.status = 'issued'
                   ) AS issued_copies

            FROM borrow_records br
            JOIN books b ON br.book_id = b.id

            WHERE br.id = ?
        """;

        String updateSql = """
            UPDATE borrow_records

            SET
                status = 'issued',
                issued_at = CURRENT_TIMESTAMP,
                due_date = datetime('now', '+14 days')

            WHERE id = ?
            AND status = 'pending'
        """;

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                try (PreparedStatement stmt = conn.prepareStatement(checkSql)) {

                    stmt.setInt(1, requestId);

                    try (ResultSet rs = stmt.executeQuery()) {

                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }

                        String status = rs.getString("status");

                        int totalCopies = rs.getInt("total_copies");
                        int issuedCopies = rs.getInt("issued_copies");

                        if (!"pending".equals(status)
                                || issuedCopies >= totalCopies) {

                            conn.rollback();
                            return false;
                        }
                    }
                }

                try (PreparedStatement stmt = conn.prepareStatement(updateSql)) {

                    stmt.setInt(1, requestId);

                    int rowsUpdated = stmt.executeUpdate();

                    if (rowsUpdated == 0) {
                        conn.rollback();
                        return false;
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e) {

                conn.rollback();
                throw e;

            } finally {

                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean rejectRequest(int requestId) {

        String sql = """
            UPDATE borrow_records

            SET status = 'rejected'

            WHERE id = ?
            AND status = 'pending'
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, requestId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    public List<BorrowRecord> getIssuedBooks() {

        List<BorrowRecord> issuedBooks = new ArrayList<>();

        String sql = """
            SELECT
                br.id AS request_id,
                br.user_id,
                u.full_name,
                u.email,
                br.book_id,
                b.title,
                b.author,
                b.cover_image,
                br.requested_at,
                br.issued_at,
                br.due_date,
                br.returned_at,
                br.status

            FROM borrow_records br

            JOIN users u ON br.user_id = u.id
            JOIN books b ON br.book_id = b.id

            WHERE br.status = 'issued'
            AND u.role = 'student'

            ORDER BY br.due_date ASC
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                BorrowRecord record = new BorrowRecord(
                    rs.getInt("request_id"),
                    rs.getInt("user_id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("cover_image"),
                    rs.getString("requested_at"),
                    rs.getString("issued_at"),
                    rs.getString("due_date"),
                    rs.getString("returned_at"),
                    rs.getString("status")
                );

                issuedBooks.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return issuedBooks;
    }

    public boolean returnBook(int requestId) {

        String sql = """
            UPDATE borrow_records

            SET
                status = 'returned',
                returned_at = CURRENT_TIMESTAMP

            WHERE id = ?
            AND status = 'issued'
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, requestId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean requestBorrow(int userId, int bookId) {

        String sql = """
            INSERT INTO borrow_records (user_id, book_id, status)
            SELECT ?, ?, 'pending'
            WHERE EXISTS (
                SELECT 1 FROM books WHERE id = ?
            )
            AND NOT EXISTS (
                SELECT 1
                FROM borrow_records
                WHERE user_id = ?
                AND book_id = ?
                AND status IN ('pending', 'issued')
            )
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.setInt(3, bookId);
            stmt.setInt(4, userId);
            stmt.setInt(5, bookId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    public java.util.Set<Integer> getRequestedBookIds(int userId) {

        java.util.Set<Integer> requestedBookIds = new java.util.HashSet<>();

        String sql = """
            SELECT book_id
            FROM borrow_records
            WHERE user_id = ?
            AND status IN ('pending', 'issued')
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    requestedBookIds.add(rs.getInt("book_id"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requestedBookIds;
    }
    
    public List<BorrowRecord> getStudentBorrowRecords(int userId) {

        List<BorrowRecord> records = new ArrayList<>();

        String sql = """
            SELECT
                br.id AS request_id,
                br.user_id,
                u.full_name,
                u.email,
                br.book_id,
                b.title,
                b.author,
                b.cover_image,
                br.requested_at,
                br.issued_at,
                br.due_date,
                br.returned_at,
                br.status

            FROM borrow_records br

            JOIN users u ON br.user_id = u.id
            JOIN books b ON br.book_id = b.id

            WHERE br.user_id = ?
            AND br.status IN ('pending', 'issued', 'returned')

            ORDER BY
                CASE br.status
                    WHEN 'pending' THEN 1
                    WHEN 'issued' THEN 2
                    WHEN 'returned' THEN 3
                END,
                br.requested_at DESC
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    BorrowRecord record = new BorrowRecord(
                        rs.getInt("request_id"),
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("cover_image"),
                        rs.getString("requested_at"),
                        rs.getString("issued_at"),
                        rs.getString("due_date"),
                        rs.getString("returned_at"),
                        rs.getString("status")
                    );

                    records.add(record);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }
}