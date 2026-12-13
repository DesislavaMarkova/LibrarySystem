package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.User;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class LoginView {
    private LibraryService libraryService;
    private SceneManager sceneManager;

    public LoginView(LibraryService libraryService, SceneManager sceneManager) {
        this.libraryService = libraryService;
        this.sceneManager = sceneManager;
    }

    public Parent createView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        TextField userField = new TextField();
        userField.setPromptText("Потребителско име");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Парола");

        Button loginBtn = new Button("Вход в системата");
        loginBtn.setOnAction(e -> {
            User user = libraryService.getUserService().login(userField.getText().trim(), passField.getText().trim());
            if (user != null) {
                libraryService.setCurrentUser(user);
                sceneManager.showDashboard();
            } else {
                sceneManager.showError("Грешно потребителско име, парола или профилът е неактивен.");
            }
        });

        root.getChildren().addAll(
                new Label("Вход в системата на Библиотеката:"),
                userField,
                passField,
                loginBtn,
                new Separator(),
                new ReaderRegistrationPanel(libraryService, sceneManager)
        );

        return root;
    }
}