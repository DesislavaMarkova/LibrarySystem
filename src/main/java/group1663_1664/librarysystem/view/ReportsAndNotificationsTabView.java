package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class ReportsAndNotificationsTabView {
    private final LibraryService lib;
    private final ReportBuilder reports;
    private final ComboBox<String> selector = SceneManager.combo(new String[]{
            "1. Подадени формуляри", "2. Справка за книги",
            "3. Справка за потребители", "4. Рейтинг на потребителите"
    }, "1. Подадени формуляри");
    private final TextArea reportArea = new TextArea();
    private final ListView<String> notifications = new ListView<>();

    public ReportsAndNotificationsTabView(LibraryService lib) {
        this.lib = lib;
        this.reports = new ReportBuilder(lib);
    }

    public Tab createTab() {
        selector.setOnAction(e -> render());
        reportArea.setEditable(false);
        reportArea.setPrefHeight(240);
        notifications.setPrefHeight(150);

        VBox root = new VBox(12,
                new HBox(10, new Label("Избери справка:"), selector, SceneManager.btn("Обнови", this::refresh)),
                reportArea, new Label("Автоматизирани известия:"), notifications);
        root.setPadding(new Insets(15));

        refresh();
        Tab tab = new Tab("Справки и известия", root);
        tab.setClosable(false);
        tab.setOnSelectionChanged(e -> { if (tab.isSelected()) refresh(); });
        return tab;
    }

    private void refresh() {
        render();
        notifications.setItems(FXCollections.observableArrayList(lib.getNotifications()));
    }

    private void render() {
        reportArea.setText(reports.build(selector.getValue().charAt(0)));
    }
}