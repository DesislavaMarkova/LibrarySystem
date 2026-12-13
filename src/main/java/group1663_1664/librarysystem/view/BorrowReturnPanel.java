package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.BookCondition;
import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.model.BorrowRecord;
import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BorrowReturnPanel extends VBox {
    private LibraryService libraryService;
    private ComboBox<Reader> readerBox;
    private ComboBox<BorrowRecord> activeBorrowsBox;

    public BorrowReturnPanel(LibraryService libraryService, SceneManager sceneManager, BookCatalogTable bookTable, Runnable onUpdate) {
        super(8);
        this.libraryService = libraryService;

        readerBox = new ComboBox<>();
        readerBox.setPromptText("Избери читател");
        ComboBox<BorrowType> typeBox = new ComboBox<>(FXCollections.observableArrayList(BorrowType.values()));
        typeBox.setValue(BorrowType.HOME);
        TextField daysField = new TextField("14");
        daysField.setPrefWidth(60);

        Button borrowBtn = new Button("Отдай избраната книга");
        borrowBtn.setOnAction(e -> {
            Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
            Reader selectedReader = readerBox.getValue();
            if (selectedBook == null || selectedReader == null) {
                sceneManager.showError("Изберете книга от таблицата и читател.");
                return;
            }
            try {
                int days = Integer.parseInt(daysField.getText().trim());
                String error = libraryService.getBookService().borrowBook(selectedReader, selectedBook, typeBox.getValue(), days);
                if (error == null) {
                    libraryService.save();
                    onUpdate.run();
                    sceneManager.showInfo("Книгата е отдадена успешно.");
                } else {
                    sceneManager.showError(error);
                }
            } catch (Exception ex) {
                sceneManager.showError("Невалиден брой дни.");
            }
        });

        activeBorrowsBox = new ComboBox<>();
        activeBorrowsBox.setPromptText("Избери заемане за връщане");
        activeBorrowsBox.setPrefWidth(320);
        ComboBox<BookCondition> condBox = new ComboBox<>(FXCollections.observableArrayList(BookCondition.values()));
        condBox.setValue(BookCondition.GOOD);

        Button returnBtn = new Button("Върни книга");
        returnBtn.setOnAction(e -> {
            BorrowRecord record = activeBorrowsBox.getValue();
            if (record == null) {
                sceneManager.showError("Изберете заемане от списъка.");
                return;
            }
            libraryService.getBookService().returnBook(record, condBox.getValue());
            libraryService.save();
            onUpdate.run();
            sceneManager.showInfo("Книгата е върната.");
        });

        HBox borrowRow = new HBox(8, new Label("Заемане:"), readerBox, typeBox, new Label("Дни:"), daysField, borrowBtn);
        HBox returnRow = new HBox(8, new Label("Връщане:"), activeBorrowsBox, condBox, returnBtn);
        getChildren().addAll(borrowRow, returnRow);
    }

    public void refresh() {
        readerBox.setItems(FXCollections.observableArrayList(libraryService.getUserService().getReaders()));
        activeBorrowsBox.setItems(FXCollections.observableArrayList(
                libraryService.getData().getBorrowRecords().stream().filter(r -> !r.isReturned()).toList()
        ));
    }
}