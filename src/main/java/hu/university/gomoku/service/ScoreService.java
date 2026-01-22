package hu.university.gomoku.service;

import java.sql.*;

public class ScoreService {
    private final Connection conn;

    public ScoreService() {
        try {
            conn = DriverManager.getConnection("jdbc:h2:./gomokuDB", "sa", "");
            createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException("DB hiba: " + e.getMessage());
        }
    }

    private void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS scores (" +
                "name VARCHAR(255) PRIMARY KEY, " +
                "wins INT)";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void recordWin(String name) {
        try {
            String select = "SELECT wins FROM scores WHERE name = ?";
            try (PreparedStatement ps = conn.prepareStatement(select)) {
                ps.setString(1, name);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    int currentWins = rs.getInt("wins");
                    String update = "UPDATE scores SET wins = ? WHERE name = ?";
                    try (PreparedStatement ups = conn.prepareStatement(update)) {
                        ups.setInt(1, currentWins + 1);
                        ups.setString(2, name);
                        ups.executeUpdate();
                    }
                } else {
                    String insert = "INSERT INTO scores (name, wins) VALUES (?, ?)";
                    try (PreparedStatement ins = conn.prepareStatement(insert)) {
                        ins.setString(1, name);
                        ins.setInt(2, 1);
                        ins.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Hiba a győzelem rögzítésekor: " + e.getMessage());
        }
    }

    public void printHighScores() {
        String sql = "SELECT name, wins FROM scores ORDER BY wins DESC";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("🏆 High Score Táblázat:");
            while (rs.next()) {
                System.out.println(rs.getString("name") + " - " + rs.getInt("wins") + " győzelem");
            }
        } catch (SQLException e) {
            System.out.println("Hiba a high score lekérdezéskor: " + e.getMessage());
        }
    }
}
