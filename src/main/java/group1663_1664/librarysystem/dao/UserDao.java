package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.model.*;
import java.time.LocalDate;
import java.util.List;

public class UserDao {
    public void saveAll(List<User> users) {
        DatabaseConnection.saveAll("users", "INSERT INTO users VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)", users, (ps, u) -> {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getFullName());
            ps.setString(4, u.getPersonalInfo());
            ps.setString(5, u.getRole().name());
            ps.setString(6, u.getApprovalDate().toString());
            ps.setInt(7, u.isActive() ? 1 : 0);
            ps.setString(8, u instanceof Operator op ? op.getDepartment() : null);
            ps.setInt(9, u instanceof Reader r ? r.getLateReturnsCount() : 0);
        });
    }

    public List<User> findAll() {
        return DatabaseConnection.loadAll("users", rs -> {
            Role role = Role.valueOf(rs.getString("role"));
            String u = rs.getString("username"), p = rs.getString("password"), n = rs.getString("full_name"), i = rs.getString("personal_info");
            User user = switch (role) {
                case ADMIN -> new Admin(u, p, n, i);
                case OPERATOR -> new Operator(u, p, n, i, rs.getString("department"));
                case READER -> new Reader(u, p, n, i);
            };
            if (user instanceof Reader r) r.setLateReturnsCount(rs.getInt("late_returns_count"));
            user.setApprovalDate(LocalDate.parse(rs.getString("approval_date")));
            user.setActive(rs.getInt("active") == 1);
            return user;
        });
    }
}