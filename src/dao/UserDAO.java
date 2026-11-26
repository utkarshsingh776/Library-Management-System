package dao;

import models.User;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserDAO {
    public boolean registerUser(User user) throws SQLException {
        String sql = "INSERT INTO users (full_name, email, password_hash) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){

            statement.setString(1, user.getFullName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPasswordHash());

            int rowsAffected = statement.executeUpdate();
            if(rowsAffected > 0) {
                ResultSet result = statement.getGeneratedKeys();
                if(result.next()) {
                    int generatedId = result.getInt(1);
                    user.setId(generatedId);
                }
            }

            return user.getId() > 0;
        }
    }
    public User getUserByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ){
            statement.setString(1, email);
            ResultSet result = statement.executeQuery();

            if(result.next()) {
                return new User(
                    result.getInt("id"),
                    result.getString("full_name"),
                    result.getString("email"),
                    result.getString("password_hash"),
                    result.getString("role"),
                    result.getString("created_at")
                );
            }
            return null;
        }   
    }
}