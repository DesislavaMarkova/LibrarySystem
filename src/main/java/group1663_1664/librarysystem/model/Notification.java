package group1663_1664.librarysystem.model;
import group1663_1664.librarysystem.enums.NotificationType;
import java.io.Serializable;
import java.time.LocalDateTime;

public class Notification implements Serializable {
    private String id;
    private NotificationType type;
    private String message;
    private LocalDateTime createdAt;
    private boolean read;

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Notification(String id, NotificationType type, String message) {
        this.id = id;
        this.type = type;
        this.message = message;
        this.createdAt = LocalDateTime.now();
        this.read = false;
    }

    public String getId() { return id; }
    public NotificationType getType() { return type; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isRead() { return read; }
    public void markAsRead() { this.read = true; }
}
