package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.BookCondition;
import group1663_1664.librarysystem.enums.BookStatus;
import group1663_1664.librarysystem.enums.BorrowType;
import java.io.Serializable;

public class Book implements Serializable {
    private String inventoryNumber;
    private String title;
    private String author;
    private String genre;
    private int publishYear;
    private BookStatus status;
    private BookCondition condition;
    private BorrowType allowedBorrowType;

    public Book(String inventoryNumber, String title, String author, String genre, int publishYear, BorrowType allowedBorrowType) {
        this.inventoryNumber = inventoryNumber;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishYear = publishYear;
        this.allowedBorrowType = allowedBorrowType;
        this.condition = BookCondition.NEW;
        this.status = (allowedBorrowType == BorrowType.READING_ROOM) ? BookStatus.READING_ROOM_ONLY : BookStatus.AVAILABLE;
    }

    public String getInventoryNumber() { return inventoryNumber; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getPublishYear() { return publishYear; }
    public BookStatus getStatus() { return status; }
    public void setStatus(BookStatus status) { this.status = status; }
    public BookCondition getCondition() { return condition; }
    public void setCondition(BookCondition condition) { this.condition = condition; }
    public BorrowType getAllowedBorrowType() { return allowedBorrowType; }
    public void setAllowedBorrowType(BorrowType allowedBorrowType) { this.allowedBorrowType = allowedBorrowType; }

    public boolean needsArchiving() {
        return (2026 - publishYear) >= 30 && status != BookStatus.ARCHIVED && status != BookStatus.DISCARDED;
    }

    public void archive() {
        this.status = BookStatus.ARCHIVED;
        this.allowedBorrowType = BorrowType.READING_ROOM;
    }

    @Override
    public String toString() {
        return inventoryNumber + " - " + title + " (" + author + ")";
    }
}
