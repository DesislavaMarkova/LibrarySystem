package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.ReaderForm;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FormsApprovalPanel extends VBox {
    private LibraryService libraryService;
    private TableView<ReaderForm> formTable;

    public FormsApprovalPanel(LibraryService libraryService, SceneManager sceneManager, Runnable onUpdate) {
        super(8);
        this.libraryService = libraryService;

        formTable = new TableView<>();
        formTable.setPrefHeight(160);

        TableColumn<ReaderForm, String> nameCol = new TableColumn<>("Кандидат");
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getApplicantName()));

        TableColumn<ReaderForm, String> userCol = new TableColumn<>("Потребителско име");
        userCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDesiredUsername()));

        TableColumn<ReaderForm, String> infoCol = new TableColumn<>("Данни");
        infoCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPersonalInfo()));

        TableColumn<ReaderForm, String> dateCol = new TableColumn<>("Дата");
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSubmissionDate().toString()));

        TableColumn<ReaderForm, String> statusCol = new TableColumn<>("Статус");
        statusCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus().name()));

        formTable.getColumns().addAll(nameCol, userCol, infoCol, dateCol, statusCol);

        Button approveBtn = new Button("Одобри формуляр");
        approveBtn.setOnAction(e -> {
            ReaderForm selected = formTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                sceneManager.showError("Изберете формуляр.");
                return;
            }
            libraryService.getUserService().approveForm(selected);
            libraryService.save();
            onUpdate.run();
            sceneManager.showInfo("Читателският профил е създаден.");
        });

        Button rejectBtn = new Button("Отхвърли");
        rejectBtn.setOnAction(e -> {
            ReaderForm selected = formTable.getSelectionModel().getSelectedItem();
            if (selected == null) {
                sceneManager.showError("Изберете формуляр.");
                return;
            }
            libraryService.getUserService().rejectForm(selected);
            libraryService.save();
            onUpdate.run();
        });

        getChildren().addAll(new Label("Подадени формуляри за читателски профил:"), formTable, new HBox(10, approveBtn, rejectBtn));
    }

    public void refresh() {
        formTable.setItems(FXCollections.observableArrayList(libraryService.getData().getForms()));
    }
}