package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.BorrowType;
import java.io.Serializable;
import java.time.LocalDate;

public class BorrowRecord implements Serializable {
    private String readerUsername;
    private String bookInventoryNumber;
    private String bookTitle;
    private BorrowType borrowType;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;

    public BorrowRecord(String readerUsername, String bookInventoryNumber, String bookTitle, BorrowType borrowType, LocalDate borrowDate, LocalDate dueDate) {
        this.readerUsername = readerUsername;
        this.bookInventoryNumber = bookInventoryNumber;
        this.bookTitle = bookTitle;
        this.borrowType = borrowType;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public String getReaderUsername() { return readerUsername; }
    public String getBookInventoryNumber() { return bookInventoryNumber; }
    public String getBookTitle() { return bookTitle; }
    public BorrowType getBorrowType() { return borrowType; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
    }
}