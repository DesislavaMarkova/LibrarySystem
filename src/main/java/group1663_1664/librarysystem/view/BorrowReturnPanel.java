package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.*;
import group1663_1664.librarysystem.model.*;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import static group1663_1664.librarysystem.view.SceneManager.*;

public class BorrowReturnPanel extends VBox {
    private final LibraryService lib;
    private final ComboBox<Reader> readers = new ComboBox<>();
    private final ComboBox<BorrowRecord> borrows = new ComboBox<>();

    public BorrowReturnPanel(LibraryService lib, SceneManager sm, TableView<Book> table, Runnable onUpdate) {
        super(8);
        this.lib = lib;
        readers.setPromptText("Избери читател");
        borrows.setPromptText("Заемане за връщане");
        borrows.setPrefWidth(320);

        ComboBox<BorrowType> type = combo(BorrowType.values(), BorrowType.HOME);
        TextField days = new TextField("14");
        days.setPrefWidth(55);
        Button borrow = btn("Отдай книга", () -> {
            Book b = table.getSelectionModel().getSelectedItem();
            Reader r = readers.getValue();
            if (b == null || r == null) { sm.error("Изберете книга и читател."); return; }
            try {
                String err = lib.getBookService().borrowBook(r, b, type.getValue(),
                        Integer.parseInt(days.getText().trim()));
                if (err != null) sm.error(err);
                else { onUpdate.run(); sm.info("Книгата е отдадена."); }
            } catch (NumberFormatException ex) {
                sm.error("Невалиден брой дни.");
            }
        });

        ComboBox<BookCondition> cond = combo(BookCondition.values(), BookCondition.GOOD);
        Button ret = btn("Върни книга", () -> {
            BorrowRecord rec = borrows.getValue();
            if (rec == null) { sm.error("Изберете заемане."); return; }
            lib.getBookService().returnBook(rec, cond.getValue());
            onUpdate.run();
            sm.info("Книгата е върната.");
        });

        getChildren().addAll(
                new HBox(8, new Label("Заемане:"), readers, type, new Label("Дни:"), days, borrow),
                new HBox(8, new Label("Връщане:"), borrows, cond, ret));
    }

    public void refresh() {
        readers.setItems(FXCollections.observableArrayList(lib.getReaders()));
        borrows.setItems(FXCollections.observableArrayList(lib.getBookService().getActiveBorrows(null)));
        borrows.getSelectionModel().clearSelection();
    }
}