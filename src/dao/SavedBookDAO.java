package dao;

import utils.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SavedBookDAO {

    public java.util.Set<Integer> getSavedBookIds(int userId) {

        java.util.Set<Integer> savedBookIds = new java.util.HashSet<>();

        String sql = """
            SELECT book_id
            FROM saved_books
            WHERE user_id = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    savedBookIds.add(rs.getInt("book_id"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return savedBookIds;
    }
    public boolean isSaved(int userId, int bookId) {

        String sql = """
            SELECT id
            FROM saved_books
            WHERE user_id = ? AND book_id = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean saveBook(int userId, int bookId) {

        String sql = """
            INSERT OR IGNORE INTO saved_books (user_id, book_id)
            VALUES (?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean removeSavedBook(int userId, int bookId) {

        String sql = """
            DELETE FROM saved_books
            WHERE user_id = ? AND book_id = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}