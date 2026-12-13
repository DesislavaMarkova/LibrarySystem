package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class BookAuditPanel extends HBox {
    public BookAuditPanel(LibraryService libraryService, SceneManager sceneManager, BookCatalogTable bookTable, Runnable onUpdate) {
        super(8);

        TextField reasonField = new TextField();
        reasonField.setPromptText("Причина (напр. повредена / старо издание)");
        reasonField.setPrefWidth(260);

        Button discardBtn = new Button("Бракувай");
        discardBtn.setOnAction(e -> {
            Book selected = bookTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                sceneManager.showError("Изберете книга от таблицата.");
                return;
            }
            libraryService.getBookService().discardBook(selected, reasonField.getText().trim(), libraryService.getCurrentUser().getUsername());
            libraryService.save();
            onUpdate.run();
            reasonField.clear();
            sceneManager.showInfo("Книгата е бракувана.");
        });

        Button archiveBtn = new Button("Архивирай (само читалня)");
        archiveBtn.setOnAction(e -> {
            Book selected = bookTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                sceneManager.showError("Изберете книга от таблицата.");
                return;
            }
            libraryService.getBookService().archiveBook(selected, reasonField.getText().trim(), libraryService.getCurrentUser().getUsername());
            libraryService.save();
            onUpdate.run();
            reasonField.clear();
            sceneManager.showInfo("Книгата е архивирана за ползване само в читалня.");
        });

        getChildren().addAll(new Label("Действие:"), reasonField, discardBtn, archiveBtn);
    }
}