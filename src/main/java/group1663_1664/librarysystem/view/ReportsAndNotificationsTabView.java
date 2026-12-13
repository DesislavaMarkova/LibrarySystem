package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.Notification;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ReportsAndNotificationsTabView {
    private LibraryService libraryService;
    private ReportBuilder reportBuilder;
    private TextArea reportArea;
    private ComboBox<String> reportSelector;
    private ListView<String> notificationList;

    public ReportsAndNotificationsTabView(LibraryService libraryService) {
        this.libraryService = libraryService;
        this.reportBuilder = new ReportBuilder(libraryService);
    }

    public Tab createTab() {
        Tab tab = new Tab("Справки и известия");
        tab.setClosable(false);

        VBox root = new VBox(12);
        root.setPadding(new Insets(15));

        reportSelector = new ComboBox<>(FXCollections.observableArrayList(
                "1. Подадени формуляри",
                "2. Справка за книги",
                "3. Справка за потребители",
                "4. Рейтинг на потребителите"
        ));
        reportSelector.setValue("1. Подадени формуляри");
        reportSelector.setOnAction(e -> generateReport());

        Button refreshBtn = new Button("Обнови данните");
        refreshBtn.setOnAction(e -> refreshAll());

        reportArea = new TextArea();
        reportArea.setEditable(false);
        reportArea.setPrefHeight(240);

        notificationList = new ListView<>();
        notificationList.setPrefHeight(150);

        root.getChildren().addAll(
                new HBox(10, new Label("Избери справка:"), reportSelector, refreshBtn),
                reportArea,
                new Label("Автоматизирани известия и събития:"),
                notificationList
        );

        refreshAll();
        tab.setOnSelectionChanged(e -> {
            if (tab.isSelected()) {
                refreshAll();
            }
        });
        tab.setContent(root);
        return tab;
    }

    private void refreshAll() {
        libraryService.getBookService().checkAutomatedNotifications();
        libraryService.save();
        generateReport();
        notificationList.getItems().clear();
        for (Notification n : libraryService.getData().getNotifications()) {
            notificationList.getItems().add("[" + n.getType() + "] " + n.getMessage());
        }
    }

    private void generateReport() {
        String selected = reportSelector.getValue();
        if (selected.startsWith("1.")) {
            reportArea.setText(reportBuilder.buildFormsReport());
        } else if (selected.startsWith("2.")) {
            reportArea.setText(reportBuilder.buildBooksReport());
        } else if (selected.startsWith("3.")) {
            reportArea.setText(reportBuilder.buildUsersReport());
        } else if (selected.startsWith("4.")) {
            reportArea.setText(reportBuilder.buildRatingReport());
        }
    }
}