package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.dao.BookAuditDao;
import group1663_1664.librarysystem.dao.BookDao;
import group1663_1664.librarysystem.dao.BorrowRecordDao;
import group1663_1664.librarysystem.dao.DatabaseConnection;
import group1663_1664.librarysystem.dao.NotificationDao;
import group1663_1664.librarysystem.dao.ReaderFormDao;
import group1663_1664.librarysystem.dao.UserDao;
import group1663_1664.librarysystem.model.User;
import java.util.List;

public class StorageService {
    private UserDao userDao = new UserDao();
    private BookDao bookDao = new BookDao();
    private ReaderFormDao readerFormDao = new ReaderFormDao();
    private BorrowRecordDao borrowRecordDao = new BorrowRecordDao();
    private NotificationDao notificationDao = new NotificationDao();
    private BookAuditDao bookAuditDao = new BookAuditDao();

    public StorageService() {
        DatabaseConnection.initializeDatabase();
    }

    public void save(LibraryData data) {
        userDao.saveAll(data.getUsers());
        bookDao.saveAll(data.getBooks());
        readerFormDao.saveAll(data.getForms());
        borrowRecordDao.saveAll(data.getBorrowRecords());
        notificationDao.saveAll(data.getNotifications());
        bookAuditDao.saveAll(data.getAuditRecords());
    }

    public LibraryData load() {
        List<User> users = userDao.findAll();
        if (users.isEmpty()) {
            return null;
        }
        LibraryData data = new LibraryData();
        data.getUsers().addAll(users);
        data.getBooks().addAll(bookDao.findAll());
        data.getForms().addAll(readerFormDao.findAll());
        data.getBorrowRecords().addAll(borrowRecordDao.findAll());
        data.getNotifications().addAll(notificationDao.findAll());
        data.getAuditRecords().addAll(bookAuditDao.findAll());
        return data;
    }
}