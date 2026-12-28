package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.model.BorrowRecord;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BorrowRecordDao {
    public void saveAll(List<BorrowRecord> records) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM borrow_records");
            }
            String sql = "INSERT INTO borrow_records (reader_username, book_inventory_number, book_title, borrow_type, borrow_date, due_date, returned) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (BorrowRecord record : records) {
                    ps.setString(1, record.getReaderUsername());
                    ps.setString(2, record.getBookInventoryNumber());
                    ps.setString(3, record.getBookTitle());
                    ps.setString(4, record.getBorrowType().name());
                    ps.setString(5, record.getBorrowDate().toString());
                    ps.setString(6, record.getDueDate().toString());
                    ps.setInt(7, record.isReturned() ? 1 : 0);
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<BorrowRecord> findAll() {
        List<BorrowRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM borrow_records";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                BorrowRecord record = new BorrowRecord(
                        rs.getString("reader_username"),
                        rs.getString("book_inventory_number"),
                        rs.getString("book_title"),
                        BorrowType.valueOf(rs.getString("borrow_type")),
                        LocalDate.parse(rs.getString("borrow_date")),
                        LocalDate.parse(rs.getString("due_date"))
                );
                record.setReturned(rs.getInt("returned") == 1);
                records.add(record);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return records;
    }
}