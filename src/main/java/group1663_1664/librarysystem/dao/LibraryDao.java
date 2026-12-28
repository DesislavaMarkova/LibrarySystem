package group1663_1664.librarysystem.dao;

import group1663_1664.librarysystem.enums.*;
import group1663_1664.librarysystem.model.*;
import java.time.LocalDate;
import java.util.List;

public class LibraryDao {
    public void saveBooks(List<Book> books) {
        DatabaseConnection.saveAll("books", "INSERT INTO books VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)", books, (ps, b) -> {
            ps.setString(1, b.getInventoryNumber());
            ps.setString(2, b.getTitle());
            ps.setString(3, b.getAuthor());
            ps.setString(4, b.getGenre());
            ps.setInt(5, b.getPublishYear());
            ps.setString(6, b.getStatus().name());
            ps.setString(7, b.getCondition().name());
            ps.setString(8, b.getAllowedBorrowType().name());
            ps.setString(9, b.getAuditNote());
        });
    }

    public List<Book> loadBooks() {
        return DatabaseConnection.loadAll("books", rs -> {
            Book b = new Book(rs.getString("inventory_number"), rs.getString("title"), rs.getString("author"),
                    rs.getString("genre"), rs.getInt("publish_year"), BorrowType.valueOf(rs.getString("allowed_borrow_type")));
            b.setStatus(BookStatus.valueOf(rs.getString("status")));
            b.setCondition(BookCondition.valueOf(rs.getString("book_condition")));
            b.setAuditNote(rs.getString("audit_note"));
            return b;
        });
    }

    public void saveForms(List<ReaderForm> forms) {
        DatabaseConnection.saveAll("reader_forms", "INSERT INTO reader_forms VALUES (?, ?, ?, ?, ?, ?, ?)", forms, (ps, f) -> {
            ps.setString(1, f.getId());
            ps.setString(2, f.getApplicantName());
            ps.setString(3, f.getDesiredUsername());
            ps.setString(4, f.getDesiredPassword());
            ps.setString(5, f.getPersonalInfo());
            ps.setString(6, f.getSubmissionDate().toString());
            ps.setString(7, f.getStatus().name());
        });
    }

    public List<ReaderForm> loadForms() {
        return DatabaseConnection.loadAll("reader_forms", rs -> {
            ReaderForm f = new ReaderForm(rs.getString("id"), rs.getString("applicant_name"),
                    rs.getString("desired_username"), rs.getString("desired_password"), rs.getString("personal_info"));
            f.setSubmissionDate(LocalDate.parse(rs.getString("submission_date")));
            f.setStatus(FormStatus.valueOf(rs.getString("status")));
            return f;
        });
    }

    public void saveBorrows(List<BorrowRecord> records) {
        DatabaseConnection.saveAll("borrow_records",
                "INSERT INTO borrow_records (reader_username, book_inventory_number, book_title, borrow_type, borrow_date, due_date, returned) VALUES (?, ?, ?, ?, ?, ?, ?)",
                records, (ps, r) -> {
                    ps.setString(1, r.getReaderUsername());
                    ps.setString(2, r.getBookInventoryNumber());
                    ps.setString(3, r.getBookTitle());
                    ps.setString(4, r.getBorrowType().name());
                    ps.setString(5, r.getBorrowDate().toString());
                    ps.setString(6, r.getDueDate().toString());
                    ps.setInt(7, r.isReturned() ? 1 : 0);
                });
    }

    public List<BorrowRecord> loadBorrows() {
        return DatabaseConnection.loadAll("borrow_records", rs -> {
            BorrowRecord r = new BorrowRecord(rs.getString("reader_username"), rs.getString("book_inventory_number"),
                    rs.getString("book_title"), BorrowType.valueOf(rs.getString("borrow_type")),
                    LocalDate.parse(rs.getString("borrow_date")), LocalDate.parse(rs.getString("due_date")));
            r.setReturned(rs.getInt("returned") == 1);
            return r;
        });
    }
}