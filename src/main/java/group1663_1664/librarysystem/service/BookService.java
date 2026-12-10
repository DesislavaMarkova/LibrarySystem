package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.enums.BookCondition;
import group1663_1664.librarysystem.enums.BookStatus;
import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.enums.NotificationType;
import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.model.BookAuditRecord;
import group1663_1664.librarysystem.model.BorrowRecord;
import group1663_1664.librarysystem.model.Notification;
import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.model.User;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookService {
    private LibraryData data;

    public BookService(LibraryData data) {
        this.data = data;
    }

    public boolean addBook(String inventoryNumber, String title, String author, String genre, int year, BorrowType borrowType) {
        for (Book b : data.getBooks()) {
            if (b.getInventoryNumber().equalsIgnoreCase(inventoryNumber)) {
                return false;
            }
        }
        Book book = new Book(inventoryNumber, title, author, genre, year, borrowType);
        data.getBooks().add(book);
        checkAutomatedNotifications();
        return true;
    }

    public String borrowBook(Reader reader, Book book, BorrowType requestedType, int days) {
        if (!reader.isActive()) {
            return "Читателят е отписан и не може да заема книги.";
        }
        if (book.getStatus() == BookStatus.BORROWED || book.getStatus() == BookStatus.DISCARDED) {
            return "Книгата не е налична за заемане.";
        }
        if (book.getAllowedBorrowType() == BorrowType.READING_ROOM && requestedType == BorrowType.HOME) {
            return "Тази книга е разрешена само за читалня.";
        }
        if (getActiveBorrowsForReader(reader.getUsername()).size() >= reader.getMaxAllowedBooks()) {
            return "Читателят е достигнал максималния лимит от книги.";
        }

        book.setStatus(BookStatus.BORROWED);
        LocalDate now = LocalDate.now();
        LocalDate dueDate = (requestedType == BorrowType.READING_ROOM) ? now : now.plusDays(days);
        BorrowRecord record = new BorrowRecord(reader.getUsername(), book.getInventoryNumber(), book.getTitle(), requestedType, now, dueDate);
        data.getBorrowRecords().add(record);
        return null;
    }

    public void returnBook(BorrowRecord record, BookCondition newCondition) {
        if (record.isReturned()) {
            return;
        }
        record.setReturned(true);

        if (LocalDate.now().isAfter(record.getDueDate())) {
            for (User user : data.getUsers()) {
                if (user instanceof Reader && user.getUsername().equals(record.getReaderUsername())) {
                    ((Reader) user).incrementLateReturns();
                }
            }
        }

        for (Book book : data.getBooks()) {
            if (book.getInventoryNumber().equals(record.getBookInventoryNumber())) {
                book.setCondition(newCondition);
                if (book.getAllowedBorrowType() == BorrowType.READING_ROOM) {
                    book.setStatus(BookStatus.READING_ROOM_ONLY);
                } else {
                    book.setStatus(BookStatus.AVAILABLE);
                }
            }
        }
    }

    public void discardBook(Book book, String reason, String operatorUsername) {
        book.setStatus(BookStatus.DISCARDED);
        book.setCondition(BookCondition.DAMAGED);
        data.getAuditRecords().add(new BookAuditRecord(book.getInventoryNumber(), book.getTitle(), BookStatus.DISCARDED, reason, operatorUsername));
    }

    public void archiveBook(Book book, String reason, String operatorUsername) {
        book.archive();
        data.getAuditRecords().add(new BookAuditRecord(book.getInventoryNumber(), book.getTitle(), BookStatus.ARCHIVED, reason, operatorUsername));
    }

    public List<BorrowRecord> getActiveBorrowsForReader(String username) {
        List<BorrowRecord> list = new ArrayList<>();
        for (BorrowRecord record : data.getBorrowRecords()) {
            if (record.getReaderUsername().equals(username) && !record.isReturned()) {
                list.add(record);
            }
        }
        return list;
    }

    public void checkAutomatedNotifications() {
        for (Book book : data.getBooks()) {
            if (book.needsArchiving()) {
                String msg = "Книга за архивиране (над 30 г.): " + book.getTitle() + " [" + book.getInventoryNumber() + "]";
                addNotificationIfMissing(NotificationType.ARCHIVING_NEEDED, msg);
            }
        }
        for (BorrowRecord record : data.getBorrowRecords()) {
            if (record.isOverdue()) {
                String msg = "Просрочена книга: " + record.getBookTitle() + " от читател " + record.getReaderUsername();
                addNotificationIfMissing(NotificationType.OVERDUE_BOOK, msg);
            }
        }
    }

    private void addNotificationIfMissing(NotificationType type, String message) {
        for (Notification n : data.getNotifications()) {
            if (n.getMessage().equals(message)) {
                return;
            }
        }
        data.getNotifications().add(new Notification(UUID.randomUUID().toString(), type, message));
    }
}