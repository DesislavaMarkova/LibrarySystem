package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.BookStatus;
import group1663_1664.librarysystem.model.BookAuditRecord;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookAuditDao {
    public void saveAll(List<BookAuditRecord> records) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM audit_records");
            }
            String sql = "INSERT INTO audit_records (inventory_number, book_title, action_status, reason, action_date, operator_username) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (BookAuditRecord record : records) {
                    ps.setString(1, record.getInventoryNumber());
                    ps.setString(2, record.getBookTitle());
                    ps.setString(3, record.getActionStatus().name());
                    ps.setString(4, record.getReason());
                    ps.setString(5, record.getActionDate().toString());
                    ps.setString(6, record.getOperatorUsername());
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<BookAuditRecord> findAll() {
        List<BookAuditRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM audit_records";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                BookAuditRecord record = new BookAuditRecord(
                        rs.getString("inventory_number"),
                        rs.getString("book_title"),
                        BookStatus.valueOf(rs.getString("action_status")),
                        rs.getString("reason"),
                        rs.getString("operator_username")
                );
                record.setActionDate(LocalDate.parse(rs.getString("action_date")));
                records.add(record);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return records;
    }
}