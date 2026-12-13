package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.service.LibraryService;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class CreateOperatorPanel extends HBox {
    public CreateOperatorPanel(LibraryService libraryService, SceneManager sceneManager) {
        super(8);

        TextField userField = new TextField();
        userField.setPromptText("Потребител");
        TextField passField = new TextField();
        passField.setPromptText("Парола");
        TextField nameField = new TextField();
        nameField.setPromptText("Име и фамилия");
        TextField infoField = new TextField();
        infoField.setPromptText("Телефон / имейл");
        TextField deptField = new TextField();
        deptField.setPromptText("Отдел");

        Button createBtn = new Button("Създай оператор");
        createBtn.setOnAction(e -> {
            boolean ok = libraryService.getUserService().createOperator(
                    userField.getText().trim(), passField.getText().trim(),
                    nameField.getText().trim(), infoField.getText().trim(), deptField.getText().trim());
            if (ok) {
                libraryService.save();
                userField.clear();
                passField.clear();
                nameField.clear();
                infoField.clear();
                deptField.clear();
                sceneManager.showInfo("Операторът е създаден успешно.");
            } else {
                sceneManager.showError("Потребителското име вече съществува.");
            }
        });

        getChildren().addAll(userField, passField, nameField, infoField, deptField, createBtn);
    }
}