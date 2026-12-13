package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;

public class ReadersManagementPanel extends VBox {
    private LibraryService libraryService;
    private TableView<Reader> readerTable;

    public ReadersManagementPanel(LibraryService libraryService, SceneManager sceneManager) {
        super(8);
        this.libraryService = libraryService;

        readerTable = new TableView<>();
        readerTable.setPrefHeight(160);

        TableColumn<Reader, String> rUserCol = new TableColumn<>("Потребител");
        rUserCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUsername()));

        TableColumn<Reader, String> rNameCol = new TableColumn<>("Име");
        rNameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFullName()));

        TableColumn<Reader, String> rDateCol = new TableColumn<>("Дата на одобрение");
        rDateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getApprovalDate().toString()));

        TableColumn<Reader, String> rActiveCol = new TableColumn<>("Статус");
        rActiveCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isActive() ? "Активен" : "Отписан"));

        TableColumn<Reader, String> rRatingCol = new TableColumn<>("Рейтинг");
        rRatingCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getLoyaltyStatus().name()));

        readerTable.getColumns().addAll(rUserCol, rNameCol, rDateCol, rActiveCol, rRatingCol);

        Button unsubBtn = new Button("Отпиши читател");
        unsubBtn.setOnAction(e -> {
            Reader selected = readerTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                sceneManager.showError("Изберете читател.");
                return;
            }
            libraryService.getUserService().unsubscribeReader(selected);
            libraryService.save();
            refresh();
            sceneManager.showInfo("Читателят е отписан.");
        });

        getChildren().addAll(new Label("Регистрирани читатели:"), readerTable, unsubBtn);
    }

    public void refresh() {
        readerTable.setItems(FXCollections.observableArrayList(libraryService.getUserService().getReaders()));
    }
}