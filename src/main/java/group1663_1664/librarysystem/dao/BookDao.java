package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.BookCondition;
import group1663_1664.librarysystem.enums.BookStatus;
import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.model.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public void saveAll(List<Book> books) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM books");
            }
            String sql = "INSERT INTO books (inventory_number, title, author, genre, publish_year, status, book_condition, allowed_borrow_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (Book book : books) {
                    ps.setString(1, book.getInventoryNumber());
                    ps.setString(2, book.getTitle());
                    ps.setString(3, book.getAuthor());
                    ps.setString(4, book.getGenre());
                    ps.setInt(5, book.getPublishYear());
                    ps.setString(6, book.getStatus().name());
                    ps.setString(7, book.getCondition().name());
                    ps.setString(8, book.getAllowedBorrowType().name());
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Book book = new Book(
                        rs.getString("inventory_number"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getInt("publish_year"),
                        BorrowType.valueOf(rs.getString("allowed_borrow_type"))
                );
                book.setStatus(BookStatus.valueOf(rs.getString("status")));
                book.setCondition(BookCondition.valueOf(rs.getString("book_condition")));
                books.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }
}