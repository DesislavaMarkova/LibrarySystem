package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.dao.*;
import group1663_1664.librarysystem.enums.*;
import group1663_1664.librarysystem.model.*;
import java.time.LocalDate;
import java.util.*;

public class LibraryService {
    private final UserDao userDao = new UserDao();
    private final LibraryDao libraryDao = new LibraryDao();
    private final List<User> users = new ArrayList<>();
    private final List<Book> books = new ArrayList<>();
    private final List<ReaderForm> forms = new ArrayList<>();
    private final List<BorrowRecord> borrows = new ArrayList<>();
    private final UserService userService;
    private final BookService bookService;
    private User currentUser;

    public LibraryService() {
        DatabaseConnection.init();
        users.addAll(userDao.findAll());
        if (users.isEmpty()) {
            seed();
        } else {
            books.addAll(libraryDao.loadBooks());
            forms.addAll(libraryDao.loadForms());
            borrows.addAll(libraryDao.loadBorrows());
        }
        userService = new UserService(this);
        bookService = new BookService(this);
    }

    private void seed() {
        users.addAll(List.of(
                new Admin("admin", "admin", "Главен Администратор", "admin@library.bg"),
                new Operator("operator", "1234", "Мария Иванова", "0888123456", "Заемна зала"),
                new Reader("ivan", "1234", "Иван Петров", "0899112233")));
        Book tutun = new Book("INV-003", "Тютюн", "Димитър Димов", "Роман", 2010, BorrowType.HOME);
        tutun.setStatus(BookStatus.BORROWED);
        books.addAll(List.of(
                new Book("INV-001", "Под игото", "Иван Вазов", "Роман", 2015, BorrowType.HOME),
                new Book("INV-002", "История славянобългарска", "Паисий Хилендарски", "История", 1985, BorrowType.READING_ROOM),
                tutun));
        borrows.add(new BorrowRecord("ivan", "INV-003", "Тютюн", BorrowType.HOME, LocalDate.now().minusDays(20), LocalDate.now().minusDays(5)));
        save();
    }

    public void save() {
        userDao.saveAll(users);
        libraryDao.saveBooks(books);
        libraryDao.saveForms(forms);
        libraryDao.saveBorrows(borrows);
    }

    public List<String> getNotifications() {
        List<String> list = new ArrayList<>();
        for (ReaderForm f : forms)
            if (f.getStatus() == FormStatus.PENDING) list.add("[ЗАЯВКА] Нов формуляр от " + f.getApplicantName()
                    + " (" + f.getDesiredUsername() + ")");
        for (Book b : books)
            if (b.needsArchiving()) list.add("[АРХИВ] Книга над 30 г.: " + b.getTitle()
                    + " [" + b.getInventoryNumber() + "]");
        for (BorrowRecord r : borrows)
            if (r.isOverdue()) list.add("[ПРОСРОЧЕНА] " + r.getBookTitle() + " - "
                    + r.getReaderUsername() + " (до " + r.getDueDate() + ")");
        return list;
    }

    public List<User> getUsers() { return users; }
    public List<Reader> getReaders() { return users.stream().filter(u
            -> u instanceof Reader).map(u -> (Reader) u).toList(); }
    public List<Book> getBooks() { return books; }
    public List<ReaderForm> getForms() { return forms; }
    public List<BorrowRecord> getBorrows() { return borrows; }
    public UserService getUserService() { return userService; }
    public BookService getBookService() { return bookService; }
    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User u) { this.currentUser = u; }
}