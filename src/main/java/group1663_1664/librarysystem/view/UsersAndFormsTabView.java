package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.*;
import group1663_1664.librarysystem.model.*;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.List;

import static group1663_1664.librarysystem.view.SceneManager.*;

public class UsersAndFormsTabView {
    private final LibraryService lib;
    private final SceneManager sm;
    private final TableView<ReaderForm> formTable = new TableView<>();
    private final TableView<Reader> readerTable = new TableView<>();

    public UsersAndFormsTabView(LibraryService lib, SceneManager sm) {
        this.lib = lib;
        this.sm = sm;
    }

    public Tab createTab() {
        formTable.setPrefHeight(160);
        formTable.getColumns().addAll(List.of(
                col("Кандидат", ReaderForm::getApplicantName), col("Потребител", ReaderForm::getDesiredUsername),
                col("Данни", ReaderForm::getPersonalInfo), col("Дата", ReaderForm::getSubmissionDate),
                col("Статус", ReaderForm::getStatus)));

        readerTable.setPrefHeight(160);
        readerTable.getColumns().addAll(List.of(
                col("Потребител", Reader::getUsername), col("Име", Reader::getFullName),
                col("Одобрен на", Reader::getApprovalDate),
                col("Статус", (Reader r) -> r.isActive() ? "Активен" : "Отписан"),
                col("Рейтинг", Reader::getLoyaltyLabel)));

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        if (lib.getCurrentUser().getRole() == Role.ADMIN) {
            root.getChildren().addAll(new Label("Нов оператор:"), operatorRow());
        }
        root.getChildren().addAll(
                new Label("Подадени формуляри:"), formTable,
                new HBox(10, btn("Одобри", () -> handleForm(true)), btn("Отхвърли", () -> handleForm(false))),
                new Label("Регистрирани читатели:"), readerTable,
                btn("Отпиши читател", () -> {
                    Reader r = readerTable.getSelectionModel().getSelectedItem();
                    if (r == null) { sm.error("Изберете читател."); return; }
                    lib.getUserService().unsubscribeReader(r);
                    refresh();
                    sm.info("Читателят е отписан.");
                }));

        refresh();
        Tab tab = new Tab("Потребители и формуляри", root);
        tab.setClosable(false);
        tab.setOnSelectionChanged(e -> { if (tab.isSelected()) refresh(); });
        return tab;
    }

    private void handleForm(boolean approve) {
        ReaderForm f = formTable.getSelectionModel().getSelectedItem();
        if (f == null || f.getStatus() != FormStatus.PENDING) { sm.error("Изберете чакащ формуляр."); return; }
        if (approve) lib.getUserService().approveForm(f);
        else lib.getUserService().rejectForm(f);
        refresh();
        if (approve) sm.info("Профилът е одобрен.");
    }

    private HBox operatorRow() {
        TextField u = field("Потребител"), p = field("Парола"), n = field("Име"), i = field("Контакт"), d = field("Отдел");
        return new HBox(8, u, p, n, i, d, btn("Създай", () -> {
            if (!lib.getUserService().createOperator(u.getText().trim(), p.getText().trim(), n.getText().trim(), i.getText().trim(), d.getText().trim())) {
                sm.error("Невалидни данни или заето име.");
                return;
            }
            u.clear(); p.clear(); n.clear(); i.clear(); d.clear();
            sm.info("Операторът е създаден.");
        }));
    }

    private void refresh() {
        formTable.setItems(FXCollections.observableArrayList(lib.getForms()));
        formTable.refresh();
        readerTable.setItems(FXCollections.observableArrayList(lib.getReaders()));
        readerTable.refresh();
    }
}