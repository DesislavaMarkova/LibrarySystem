package group1663_1664.librarysystem.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS users ("
                    + "username TEXT PRIMARY KEY,"
                    + "password TEXT NOT NULL,"
                    + "full_name TEXT NOT NULL,"
                    + "personal_info TEXT,"
                    + "role TEXT NOT NULL,"
                    + "approval_date TEXT NOT NULL,"
                    + "active INTEGER NOT NULL,"
                    + "department TEXT,"
                    + "late_returns_count INTEGER NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS books ("
                    + "inventory_number TEXT PRIMARY KEY,"
                    + "title TEXT NOT NULL,"
                    + "author TEXT NOT NULL,"
                    + "genre TEXT,"
                    + "publish_year INTEGER NOT NULL,"
                    + "status TEXT NOT NULL,"
                    + "book_condition TEXT NOT NULL,"
                    + "allowed_borrow_type TEXT NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS reader_forms ("
                    + "id TEXT PRIMARY KEY,"
                    + "applicant_name TEXT NOT NULL,"
                    + "desired_username TEXT NOT NULL,"
                    + "desired_password TEXT NOT NULL,"
                    + "personal_info TEXT,"
                    + "submission_date TEXT NOT NULL,"
                    + "status TEXT NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS borrow_records ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "reader_username TEXT NOT NULL,"
                    + "book_inventory_number TEXT NOT NULL,"
                    + "book_title TEXT NOT NULL,"
                    + "borrow_type TEXT NOT NULL,"
                    + "borrow_date TEXT NOT NULL,"
                    + "due_date TEXT NOT NULL,"
                    + "returned INTEGER NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS notifications ("
                    + "id TEXT PRIMARY KEY,"
                    + "type TEXT NOT NULL,"
                    + "message TEXT NOT NULL,"
                    + "created_at TEXT NOT NULL,"
                    + "is_read INTEGER NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS audit_records ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "inventory_number TEXT NOT NULL,"
                    + "book_title TEXT NOT NULL,"
                    + "action_status TEXT NOT NULL,"
                    + "reason TEXT,"
                    + "action_date TEXT NOT NULL,"
                    + "operator_username TEXT NOT NULL)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}