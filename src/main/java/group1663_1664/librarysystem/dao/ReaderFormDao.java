package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.FormStatus;
import group1663_1664.librarysystem.model.ReaderForm;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReaderFormDao {
    public void saveAll(List<ReaderForm> forms) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM reader_forms");
            }
            String sql = "INSERT INTO reader_forms (id, applicant_name, desired_username, desired_password, personal_info, submission_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (ReaderForm form : forms) {
                    ps.setString(1, form.getId());
                    ps.setString(2, form.getApplicantName());
                    ps.setString(3, form.getDesiredUsername());
                    ps.setString(4, form.getDesiredPassword());
                    ps.setString(5, form.getPersonalInfo());
                    ps.setString(6, form.getSubmissionDate().toString());
                    ps.setString(7, form.getStatus().name());
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<ReaderForm> findAll() {
        List<ReaderForm> forms = new ArrayList<>();
        String sql = "SELECT * FROM reader_forms";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                ReaderForm form = new ReaderForm(
                        rs.getString("id"),
                        rs.getString("applicant_name"),
                        rs.getString("desired_username"),
                        rs.getString("desired_password"),
                        rs.getString("personal_info")
                );
                form.setSubmissionDate(LocalDate.parse(rs.getString("submission_date")));
                form.setStatus(FormStatus.valueOf(rs.getString("status")));
                forms.add(form);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return forms;
    }
}