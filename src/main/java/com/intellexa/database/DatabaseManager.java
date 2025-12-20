package com.intellexa.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:intellexa.db";
    private static DatabaseManager instance;

    private DatabaseManager() {
        initialize();
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private void initialize() {
        String sql = "CREATE TABLE IF NOT EXISTS chats (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "sender TEXT NOT NULL," +
                     "content TEXT NOT NULL," +
                     "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP" +
                     ");";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
            // In a real app, we might want to throw a RuntimeException or handle this more gracefully up the stack
            // For now, printing stack trace as per "User-friendly Alert" requirement will be handled in Controller which calls this.
        }
    }

    public void saveMessage(String sender, String content) throws SQLException {
        String sql = "INSERT INTO chats(sender, content) VALUES(?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, sender);
            pstmt.setString(2, content);
            pstmt.executeUpdate();
        }
    }

    public List<String> getHistory() throws SQLException {
        List<String> history = new ArrayList<>();
        String sql = "SELECT sender, content FROM chats ORDER BY id ASC";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String sender = rs.getString("sender");
                String content = rs.getString("content");
                history.add(sender + ": " + content);
            }
        }
        return history;
    }
}
