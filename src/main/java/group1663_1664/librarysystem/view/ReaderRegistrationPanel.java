package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.service.LibraryService;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class ReaderRegistrationPanel extends VBox {
    public ReaderRegistrationPanel(LibraryService libraryService, SceneManager sceneManager) {
        super(8);

        TextField nameField = new TextField();
        nameField.setPromptText("Трите имена");

        TextField userField = new TextField();
        userField.setPromptText("Желано потребителско име");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Желана парола");

        TextField infoField = new TextField();
        infoField.setPromptText("Телефон или имейл за връзка");

        Button submitBtn = new Button("Подай формуляр за читателски профил");
        submitBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String user = userField.getText().trim();
            String pass = passField.getText().trim();
            String info = infoField.getText().trim();

            if (name.isEmpty() || user.isEmpty() || pass.isEmpty() || info.isEmpty()) {
                sceneManager.showError("Попълнете всички полета във формуляра.");
                return;
            }

            boolean ok = libraryService.getUserService().submitReaderForm(name, user, pass, info);
            if (ok) {
                libraryService.save();
                nameField.clear();
                userField.clear();
                passField.clear();
                infoField.clear();
                sceneManager.showInfo("Формулярът е подаден успешно! Очаквайте одобрение от оператор.");
            } else {
                sceneManager.showError("Това потребителско име вече е заето.");
            }
        });

        getChildren().addAll(
                new Label("Нямате профил? Подайте заявка за читател:"),
                nameField, userField, passField, infoField, submitBtn
        );
    }
}