package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.BookStatus;
import java.io.Serializable;
import java.time.LocalDate;

public class BookAuditRecord implements Serializable {
    private String inventoryNumber;
    private String bookTitle;
    private BookStatus actionStatus;
    private String reason;
    private LocalDate actionDate;
    private String operatorUsername;

    public void setActionDate(LocalDate actionDate) { this.actionDate = actionDate; }

    public BookAuditRecord(String inventoryNumber, String bookTitle, BookStatus actionStatus, String reason, String operatorUsername) {
        this.inventoryNumber = inventoryNumber;
        this.bookTitle = bookTitle;
        this.actionStatus = actionStatus;
        this.reason = reason;
        this.actionDate = LocalDate.now();
        this.operatorUsername = operatorUsername;
    }

    public String getInventoryNumber() { return inventoryNumber; }
    public String getBookTitle() { return bookTitle; }
    public BookStatus getActionStatus() { return actionStatus; }
    public String getReason() { return reason; }
    public LocalDate getActionDate() { return actionDate; }
    public String getOperatorUsername() { return operatorUsername; }
}
