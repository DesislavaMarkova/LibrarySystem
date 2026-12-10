package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.model.Admin;
import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.model.BorrowRecord;
import group1663_1664.librarysystem.model.Operator;
import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.model.User;
import java.time.LocalDate;

public class LibraryService {
    private LibraryData data;
    private StorageService storageService;
    private UserService userService;
    private BookService bookService;
    private User currentUser;

    public LibraryService() {
        this.storageService = new StorageService();
        this.data = storageService.load();
        if (this.data == null) {
            this.data = new LibraryData();
            seedInitialData();
        }
        this.userService = new UserService(data);
        this.bookService = new BookService(data);
        this.bookService.checkAutomatedNotifications();
        save();
    }

    private void seedInitialData() {
        data.getUsers().add(new Admin("admin", "admin", "Главен Администратор", "admin@library.bg"));
        data.getUsers().add(new Operator("operator", "1234", "Мария Иванова", "0888123456", "Заемна зала"));
        data.getUsers().add(new Reader("ivan", "1234", "Иван Петров", "0899112233"));

        data.getBooks().add(new Book("INV-001", "Под игото", "Иван Вазов", "Роман", 2015, BorrowType.HOME));
        data.getBooks().add(new Book("INV-002", "История славянобългарска", "Паисий Хилендарски", "История", 1985, BorrowType.READING_ROOM));
        data.getBooks().add(new Book("INV-003", "Тютюн", "Димитър Димов", "Роман", 2010, BorrowType.HOME));

        data.getBorrowRecords().add(new BorrowRecord("ivan", "INV-003", "Тютюн", BorrowType.HOME, LocalDate.now().minusDays(20), LocalDate.now().minusDays(5)));
    }

    public void save() {
        storageService.save(data);
    }

    public LibraryData getData() { return data; }
    public UserService getUserService() { return userService; }
    public BookService getBookService() { return bookService; }
    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User currentUser) { this.currentUser = currentUser; }
}