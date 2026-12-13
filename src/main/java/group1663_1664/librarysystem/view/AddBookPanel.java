package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class AddBookPanel extends HBox {
    public AddBookPanel(LibraryService libraryService, SceneManager sceneManager, Runnable onUpdate) {
        super(8);

        TextField invField = new TextField();
        invField.setPromptText("Инв. номер");
        TextField titleField = new TextField();
        titleField.setPromptText("Заглавие");
        TextField authorField = new TextField();
        authorField.setPromptText("Автор");
        TextField genreField = new TextField();
        genreField.setPromptText("Жанр");
        TextField yearField = new TextField();
        yearField.setPromptText("Година");
        yearField.setPrefWidth(70);

        ComboBox<BorrowType> borrowTypeBox = new ComboBox<>(FXCollections.observableArrayList(BorrowType.values()));
        borrowTypeBox.setValue(BorrowType.HOME);

        Button addBtn = new Button("Добави книга");
        addBtn.setOnAction(e -> {
            try {
                int year = Integer.parseInt(yearField.getText().trim());
                boolean ok = libraryService.getBookService().addBook(
                        invField.getText().trim(), titleField.getText().trim(),
                        authorField.getText().trim(), genreField.getText().trim(), year, borrowTypeBox.getValue());
                if (ok) {
                    libraryService.save();
                    onUpdate.run();
                    invField.clear();
                    titleField.clear();
                    authorField.clear();
                    genreField.clear();
                    yearField.clear();
                    sceneManager.showInfo("Книгата е добавена успешно.");
                } else {
                    sceneManager.showError("Вече има книга с този инвентарен номер.");
                }
            } catch (Exception ex) {
                sceneManager.showError("Въведете валидна година.");
            }
        });

        getChildren().addAll(invField, titleField, authorField, genreField, yearField, borrowTypeBox, addBtn);
    }
}