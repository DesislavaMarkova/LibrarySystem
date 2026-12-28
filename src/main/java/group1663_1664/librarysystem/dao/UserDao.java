package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.model.Admin;
import group1663_1664.librarysystem.model.Operator;
import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    public void saveAll(List<User> users) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM users");
            }
            String sql = "INSERT INTO users (username, password, full_name, personal_info, role, approval_date, active, department, late_returns_count) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (User user : users) {
                    ps.setString(1, user.getUsername());
                    ps.setString(2, user.getPassword());
                    ps.setString(3, user.getFullName());
                    ps.setString(4, user.getPersonalInfo());
                    ps.setString(5, user.getRole().name());
                    ps.setString(6, user.getApprovalDate().toString());
                    ps.setInt(7, user.isActive() ? 1 : 0);
                    if (user instanceof Operator) {
                        ps.setString(8, ((Operator) user).getDepartment());
                    } else {
                        ps.setString(8, null);
                    }
                    if (user instanceof Reader) {
                        ps.setInt(9, ((Reader) user).getLateReturnsCount());
                    } else {
                        ps.setInt(9, 0);
                    }
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String username = rs.getString("username");
                String password = rs.getString("password");
                String fullName = rs.getString("full_name");
                String personalInfo = rs.getString("personal_info");
                Role role = Role.valueOf(rs.getString("role"));
                LocalDate approvalDate = LocalDate.parse(rs.getString("approval_date"));
                boolean active = rs.getInt("active") == 1;

                User user;
                if (role == Role.ADMIN) {
                    user = new Admin(username, password, fullName, personalInfo);
                } else if (role == Role.OPERATOR) {
                    user = new Operator(username, password, fullName, personalInfo, rs.getString("department"));
                } else {
                    Reader reader = new Reader(username, password, fullName, personalInfo);
                    reader.setLateReturnsCount(rs.getInt("late_returns_count"));
                    user = reader;
                }
                user.setApprovalDate(approvalDate);
                user.setActive(active);
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
}