package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.model.BookAuditRecord;
import group1663_1664.librarysystem.model.BorrowRecord;
import group1663_1664.librarysystem.model.Notification;
import group1663_1664.librarysystem.model.ReaderForm;
import group1663_1664.librarysystem.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class LibraryData implements Serializable {
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    private List<ReaderForm> forms = new ArrayList<>();
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private List<Notification> notifications = new ArrayList<>();
    private List<BookAuditRecord> auditRecords = new ArrayList<>();

    public List<User> getUsers() { return users; }
    public List<Book> getBooks() { return books; }
    public List<ReaderForm> getForms() { return forms; }
    public List<BorrowRecord> getBorrowRecords() { return borrowRecords; }
    public List<Notification> getNotifications() { return notifications; }
    public List<BookAuditRecord> getAuditRecords() { return auditRecords; }
}