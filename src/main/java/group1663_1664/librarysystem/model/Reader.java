package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.Role;

public class Reader extends User {
    public static final int MAX_BOOKS = 5;
    private int lateReturnsCount;

    public Reader(String username, String password, String fullName, String personalInfo) {
        super(username, password, fullName, personalInfo, Role.READER);
    }

    public int getLateReturnsCount() { return lateReturnsCount; }
    public void setLateReturnsCount(int count) { this.lateReturnsCount = count; }
    public void incrementLateReturns() { lateReturnsCount++; }
    public int getMaxAllowedBooks() { return MAX_BOOKS; }

    @Override
    public String getLoyaltyLabel() { return lateReturnsCount > 0 ? "НЕЛОЯЛЕН" : "ЛОЯЛЕН"; }

    @Override
    public String getRoleDescription() { return "Читател (лимит: " + MAX_BOOKS + ")"; }
}