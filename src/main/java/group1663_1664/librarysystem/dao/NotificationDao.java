package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.NotificationType;
import group1663_1664.librarysystem.model.Notification;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class NotificationDao {
    public void saveAll(List<Notification> notifications) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM notifications");
            }
            String sql = "INSERT INTO notifications (id, type, message, created_at, is_read) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (Notification n : notifications) {
                    ps.setString(1, n.getId());
                    ps.setString(2, n.getType().name());
                    ps.setString(3, n.getMessage());
                    ps.setString(4, n.getCreatedAt().toString());
                    ps.setInt(5, n.isRead() ? 1 : 0);
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Notification> findAll() {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT * FROM notifications";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Notification n = new Notification(
                        rs.getString("id"),
                        NotificationType.valueOf(rs.getString("type")),
                        rs.getString("message")
                );
                n.setCreatedAt(LocalDateTime.parse(rs.getString("created_at")));
                if (rs.getInt("is_read") == 1) {
                    n.markAsRead();
                }
                notifications.add(n);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return notifications;
    }
}