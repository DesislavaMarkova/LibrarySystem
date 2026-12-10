package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.LoyaltyStatus;
import group1663_1664.librarysystem.enums.Role;
import java.io.Serializable;
import java.time.LocalDate;

public class User implements Serializable {
    private String username;
    private String password;
    private String fullName;
    private String personalInfo;
    private Role role;
    private LocalDate approvalDate;
    private boolean active;
    private int lateReturnsCount;

    public User(String username, String password, String fullName, String personalInfo, Role role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.personalInfo = personalInfo;
        this.role = role;
        this.approvalDate = LocalDate.now();
        this.active = true;
        this.lateReturnsCount = 0;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getPersonalInfo() { return personalInfo; }
    public Role getRole() { return role; }
    public LocalDate getApprovalDate() { return approvalDate; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public int getLateReturnsCount() { return lateReturnsCount; }
    public void incrementLateReturns() { this.lateReturnsCount++; }

    public LoyaltyStatus getLoyaltyStatus() {
        return lateReturnsCount > 0 ? LoyaltyStatus.DISLOYAL : LoyaltyStatus.LOYAL;
    }

    @Override
    public String toString() {
        return fullName + " (" + username + ")";
    }
}