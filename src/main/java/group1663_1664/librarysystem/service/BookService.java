package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.enums.*;
import group1663_1664.librarysystem.model.*;
import java.time.LocalDate;
import java.util.List;

public class BookService {
    private final LibraryService lib;

    public BookService(LibraryService lib) {
        this.lib = lib;
    }

    public boolean addBook(String inv, String title, String author, String genre, int year, BorrowType type) {
        if (inv.isEmpty() || title.isEmpty() || lib.getBooks().stream().anyMatch
                (b -> b.getInventoryNumber().equalsIgnoreCase(inv))) return false;
        lib.getBooks().add(new Book(inv, title, author, genre, year, type));
        lib.save();
        return true;
    }

    public String borrowBook(Reader reader, Book book, BorrowType type, int days) {
        if (!reader.isActive()) return "Читателят е отписан и не може да заема книги.";
        if (book.getStatus() == BookStatus.BORROWED || book.getStatus() == BookStatus.DISCARDED)
            return "Книгата не е налична.";
        if (book.getAllowedBorrowType() == BorrowType.READING_ROOM && type == BorrowType.HOME)
            return "Книгата е разрешена само за читалня.";
        if (type == BorrowType.HOME && days <= 0)
            return "Броят дни трябва да е положителен.";
        if (getActiveBorrows(reader.getUsername()).size() >= reader.getMaxAllowedBooks())
            return "Достигнат лимит от книги.";

        book.setStatus(BookStatus.BORROWED);
        LocalDate now = LocalDate.now();
        lib.getBorrows().add(new BorrowRecord(reader.getUsername(), book.getInventoryNumber(), book.getTitle(),
                type, now, type == BorrowType.READING_ROOM ? now : now.plusDays(days)));
        lib.save();
        return null;
    }

    public void returnBook(BorrowRecord record, BookCondition cond) {
        if (record.isReturned()) return;
        record.setReturned(true);
        if (LocalDate.now().isAfter(record.getDueDate()))
            lib.getReaders().stream().filter(r
                    -> r.getUsername().equals(record.getReaderUsername())).findFirst().ifPresent(Reader::incrementLateReturns);
        lib.getBooks().stream().filter(b
                -> b.getInventoryNumber().equals(record.getBookInventoryNumber())).findFirst().ifPresent(b -> {
            b.setCondition(cond);
            if (b.getAuditNote().contains("Архивирана")) b.setStatus(BookStatus.ARCHIVED);
            else b.setStatus(b.getAllowedBorrowType() == BorrowType.READING_ROOM
                    ? BookStatus.READING_ROOM_ONLY : BookStatus.AVAILABLE);
        });
        lib.save();
    }

    public void discardBook(Book book, String reason, String op) {
        book.setStatus(BookStatus.DISCARDED);
        book.setCondition(BookCondition.DAMAGED);
        book.addAuditNote(LocalDate.now() + " | Бракувана от " + op + (reason.isEmpty() ? "" : ": " + reason));
        lib.save();
    }

    public void archiveBook(Book book, String reason, String op) {
        book.archive();
        book.addAuditNote(LocalDate.now() + " | Архивирана от " + op + (reason.isEmpty() ? "" : ": " + reason));
        lib.save();
    }

    public List<BorrowRecord> getActiveBorrows(String username) {
        return lib.getBorrows().stream().filter(r -> !r.isReturned() &&
                (username == null || r.getReaderUsername().equals(username))).toList();
    }
}