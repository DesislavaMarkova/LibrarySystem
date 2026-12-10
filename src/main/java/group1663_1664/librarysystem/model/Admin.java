package group1663_1664.librarysystem.model;

import group1663_1664.librarysystem.enums.Role;

public class Admin extends User {
    public Admin(String username, String password, String fullName, String personalInfo) {
        super(username, password, fullName, personalInfo, Role.ADMIN);
    }

    @Override
    public String getRoleDescription() {
        return "Администратор - управление на оператори и пълен достъп";
    }
}