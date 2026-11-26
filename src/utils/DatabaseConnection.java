package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection getConnection() throws SQLException{
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC Drive not found", e);
        }
        String url = "jdbc:sqlite:/Applications/apache-tomcat-11.0.27/webapps/LMS/WEB-INF/data/library.db";
        return DriverManager.getConnection(url);
    }
}