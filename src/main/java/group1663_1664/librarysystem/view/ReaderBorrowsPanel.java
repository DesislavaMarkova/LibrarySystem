package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.BorrowRecord;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;

public class ReaderBorrowsPanel extends VBox {
    public ReaderBorrowsPanel(LibraryService libraryService) {
        super(5);

        TableView<BorrowRecord> myTable = new TableView<>();
        myTable.setPrefHeight(160);

        TableColumn<BorrowRecord, String> bookCol = new TableColumn<>("Заета книга");
        bookCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getBookTitle()));

        TableColumn<BorrowRecord, String> dueCol = new TableColumn<>("Краен срок");
        dueCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDueDate().toString()));

        TableColumn<BorrowRecord, String> statusCol = new TableColumn<>("Статус");
        statusCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isOverdue() ? "ПРОСРОЧЕНА" : "В срок"));

        myTable.getColumns().addAll(bookCol, dueCol, statusCol);
        myTable.setItems(FXCollections.observableArrayList(
                libraryService.getBookService().getActiveBorrowsForReader(libraryService.getCurrentUser().getUsername())
        ));

        getChildren().addAll(new Label("Моите текущи заети книги:"), myTable);
    }
}