package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.User;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import static group1663_1664.librarysystem.view.SceneManager.*;

public class LoginView {
    private final LibraryService lib;
    private final SceneManager sm;

    public LoginView(LibraryService lib, SceneManager sm) {
        this.lib = lib;
        this.sm = sm;
    }

    public Parent createView() {
        TextField u = field("Потребителско име");
        PasswordField p = new PasswordField();
        p.setPromptText("Парола");

        TextField rName = field("Трите имена");
        TextField rUser = field("Желано потребителско име");
        PasswordField rPass = new PasswordField();
        rPass.setPromptText("Желана парола");
        TextField rInfo = field("Телефон или имейл за връзка");

        Button loginBtn = btn("Вход в системата", () -> {
            User user = lib.getUserService().login(u.getText().trim(), p.getText().trim());
            if (user == null) {
                sm.error("Грешно потребителско име, парола или профилът е неактивен.");
            } else {
                lib.setCurrentUser(user);
                sm.showDashboard();
            }
        });

        Button submitBtn = btn("Подай формуляр за читателски профил", () -> {
            String name = rName.getText().trim(), user = rUser.getText().trim();
            String pass = rPass.getText().trim(), info = rInfo.getText().trim();
            if (name.isEmpty() || user.isEmpty() || pass.isEmpty() || info.isEmpty()) {
                sm.error("Попълнете всички полета във формуляра.");
            } else if (lib.getUserService().submitForm(name, user, pass, info)) {
                rName.clear(); rUser.clear(); rPass.clear(); rInfo.clear();
                sm.info("Формулярът е подаден! Очаквайте одобрение от оператор.");
            } else {
                sm.error("Това потребителско име вече е заето или има чакаща заявка.");
            }
        });

        VBox root = new VBox(8,
                new Label("Вход в системата на Библиотеката:"), u, p, loginBtn,
                new Separator(),
                new Label("Нямате профил? Подайте заявка за читател:"), rName, rUser, rPass, rInfo, submitBtn);
        root.setPadding(new Insets(20));
        return root;
    }
}