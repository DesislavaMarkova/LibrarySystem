package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.Role;
import java.time.LocalDate;

public abstract class User {
    private String username, password, fullName, personalInfo;
    private Role role;
    private LocalDate approvalDate = LocalDate.now();
    private boolean active = true;

    public User(String username, String password, String fullName, String personalInfo, Role role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.personalInfo = personalInfo;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getPersonalInfo() { return personalInfo; }
    public Role getRole() { return role; }
    public LocalDate getApprovalDate() { return approvalDate; }
    public void setApprovalDate(LocalDate d) { this.approvalDate = d; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public abstract String getRoleDescription();
    public String getLoyaltyLabel() { return "ЛОЯЛЕН"; }

    @Override
    public String toString() { return fullName + " (" + username + ")"; }
}