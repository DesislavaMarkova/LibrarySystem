package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.model.*;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.util.List;

import static group1663_1664.librarysystem.view.SceneManager.col;

public class BooksTabView {
    private final LibraryService lib;
    private final SceneManager sm;
    private final TableView<Book> bookTable = new TableView<>();
    private BorrowReturnPanel borrowPanel;

    public BooksTabView(LibraryService lib, SceneManager sm) {
        this.lib = lib;
        this.sm = sm;
    }

    public Tab createTab() {
        bookTable.setPrefHeight(240);
        bookTable.getColumns().addAll(List.of(
                col("Инв. №", Book::getInventoryNumber), col("Заглавие", Book::getTitle),
                col("Автор", Book::getAuthor), col("Жанр", Book::getGenre),
                col("Година", Book::getPublishYear), col("Състояние", Book::getCondition),
                col("Статус", Book::getStatus), col("Ползване", Book::getAllowedBorrowType)));

        VBox root = new VBox(10, new Label("Каталог с книги:"), bookTable);
        root.setPadding(new Insets(15));
        Role role = lib.getCurrentUser().getRole();
        if (role == Role.ADMIN || role == Role.OPERATOR) {
            borrowPanel = new BorrowReturnPanel(lib, sm, bookTable, this::refresh);
            root.getChildren().addAll(new BookActionsPanel(lib, sm, bookTable, this::refresh), borrowPanel);
        } else {
            root.getChildren().add(readerBorrowsBox());
        }

        refresh();
        Tab tab = new Tab("Книги и заемане", root);
        tab.setClosable(false);
        tab.setOnSelectionChanged(e -> { if (tab.isSelected()) refresh(); });
        return tab;
    }

    private VBox readerBorrowsBox() {
        TableView<BorrowRecord> my = new TableView<>();
        my.setPrefHeight(160);
        my.getColumns().addAll(List.of(
                col("Заета книга", BorrowRecord::getBookTitle),
                col("Краен срок", BorrowRecord::getDueDate),
                col("Статус", (BorrowRecord r) -> r.isOverdue() ? "ПРОСРОЧЕНА" : "В срок")));
        my.setItems(FXCollections.observableArrayList(
                lib.getBookService().getActiveBorrows(lib.getCurrentUser().getUsername())));
        return new VBox(5, new Label("Моите текущи заети книги:"), my);
    }

    private void refresh() {
        bookTable.setItems(FXCollections.observableArrayList(lib.getBooks()));
        bookTable.refresh();
        if (borrowPanel != null) borrowPanel.refresh();
    }
}