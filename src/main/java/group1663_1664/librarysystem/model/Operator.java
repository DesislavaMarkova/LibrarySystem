package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.Role;

public class Operator extends User {
    private String department;

    public Operator(String username, String password, String fullName, String personalInfo, String department) {
        super(username, password, fullName, personalInfo, Role.OPERATOR);
        this.department = department;
    }

    public String getDepartment() { return department; }

    @Override
    public String getRoleDescription() {
        return "Оператор (" + department + ") - обслужване на читатели и книги";
    }
}