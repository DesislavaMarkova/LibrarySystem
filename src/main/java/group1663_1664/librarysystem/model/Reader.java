package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.LoyaltyStatus;
import group1663_1664.librarysystem.enums.Role;

public class Reader extends User {
    private int lateReturnsCount;
    private int maxAllowedBooks;

    public void setLateReturnsCount(int lateReturnsCount) { this.lateReturnsCount = lateReturnsCount; }

    public Reader(String username, String password, String fullName, String personalInfo) {
        super(username, password, fullName, personalInfo, Role.READER);
        this.lateReturnsCount = 0;
        this.maxAllowedBooks = 5;
    }

    public int getLateReturnsCount() { return lateReturnsCount; }
    public void incrementLateReturns() { this.lateReturnsCount++; }
    public int getMaxAllowedBooks() { return maxAllowedBooks; }

    @Override
    public LoyaltyStatus getLoyaltyStatus() {
        return lateReturnsCount > 0 ? LoyaltyStatus.DISLOYAL : LoyaltyStatus.LOYAL;
    }

    @Override
    public String getRoleDescription() {
        return "Читател - заемане на книги (лимит: " + maxAllowedBooks + ")";
    }
}