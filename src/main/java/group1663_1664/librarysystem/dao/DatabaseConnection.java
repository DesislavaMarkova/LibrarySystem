package group1663_1664.librarysystem.dao;

import java.sql.*;
import java.util.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:library.db";

    @FunctionalInterface
    public interface SqlConsumer<T> { void accept(PreparedStatement ps, T item) throws SQLException; }

    @FunctionalInterface
    public interface SqlMapper<T> { T map(ResultSet rs) throws SQLException; }

    public static void init() {
        try (Connection c = DriverManager.getConnection(URL); Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS users (username TEXT PRIMARY KEY, password TEXT, full_name TEXT, personal_info TEXT, role TEXT, approval_date TEXT, active INTEGER, department TEXT, late_returns_count INTEGER)");
            s.execute("CREATE TABLE IF NOT EXISTS books (inventory_number TEXT PRIMARY KEY, title TEXT, author TEXT, genre TEXT, publish_year INTEGER, status TEXT, book_condition TEXT, allowed_borrow_type TEXT, audit_note TEXT)");
            s.execute("CREATE TABLE IF NOT EXISTS reader_forms (id TEXT PRIMARY KEY, applicant_name TEXT, desired_username TEXT, desired_password TEXT, personal_info TEXT, submission_date TEXT, status TEXT)");
            s.execute("CREATE TABLE IF NOT EXISTS borrow_records (id INTEGER PRIMARY KEY AUTOINCREMENT, reader_username TEXT, book_inventory_number TEXT, book_title TEXT, borrow_type TEXT, borrow_date TEXT, due_date TEXT, returned INTEGER)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static <T> void saveAll(String table, String insertSql, List<T> items, SqlConsumer<T> binder) {
        try (Connection c = DriverManager.getConnection(URL)) {
            c.setAutoCommit(false);
            try (Statement s = c.createStatement()) { s.executeUpdate("DELETE FROM " + table); }
            try (PreparedStatement ps = c.prepareStatement(insertSql)) {
                for (T item : items) {
                    binder.accept(ps, item);
                    ps.executeUpdate();
                }
            }
            c.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static <T> List<T> loadAll(String table, SqlMapper<T> mapper) {
        List<T> list = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(URL);
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM " + table)) {
            while (rs.next()) list.add(mapper.map(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}