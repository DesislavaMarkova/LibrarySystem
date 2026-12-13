package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.Book;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import java.util.List;

public class BookCatalogTable extends TableView<Book> {
    public BookCatalogTable() {
        setPrefHeight(240);

        TableColumn<Book, String> invCol = new TableColumn<>("Инв. №");
        invCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getInventoryNumber()));

        TableColumn<Book, String> titleCol = new TableColumn<>("Заглавие");
        titleCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitle()));

        TableColumn<Book, String> authorCol = new TableColumn<>("Автор");
        authorCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAuthor()));

        TableColumn<Book, String> genreCol = new TableColumn<>("Жанр");
        genreCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGenre()));

        TableColumn<Book, String> yearCol = new TableColumn<>("Година");
        yearCol.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getPublishYear())));

        TableColumn<Book, String> condCol = new TableColumn<>("Състояние");
        condCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCondition().name()));

        TableColumn<Book, String> statusCol = new TableColumn<>("Статус");
        statusCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus().name()));

        TableColumn<Book, String> typeCol = new TableColumn<>("Ползване");
        typeCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAllowedBorrowType().name()));

        getColumns().addAll(invCol, titleCol, authorCol, genreCol, yearCol, condCol, statusCol, typeCol);
    }

    public void updateItems(List<Book> books) {
        setItems(FXCollections.observableArrayList(books));
    }
}