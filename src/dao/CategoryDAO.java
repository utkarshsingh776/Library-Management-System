package dao;

import models.Category;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    public List<Category> getAllCategories() {

        List<Category> categories = new ArrayList<>();

        String sql = """
            SELECT
                c.id,
                c.name,
                COUNT(b.id) AS book_count

            FROM categories c

            LEFT JOIN books b ON c.id = b.category_id

            GROUP BY c.id, c.name

            ORDER BY c.id ASC
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                Category category = new Category(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("book_count")
                );

                categories.add(category);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }
    public Category getCategoryById(int categoryId) {

        String sql = """
            SELECT
                c.id,
                c.name,
                COUNT(b.id) AS book_count

            FROM categories c

            LEFT JOIN books b ON c.id = b.category_id

            WHERE c.id = ?

            GROUP BY c.id, c.name
        """;

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, categoryId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    return new Category(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("book_count")
                    );
                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}