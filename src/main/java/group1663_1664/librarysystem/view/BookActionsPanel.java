package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.BorrowType;
import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import static group1663_1664.librarysystem.view.SceneManager.*;

public class BookActionsPanel extends VBox {
    private final LibraryService lib;
    private final SceneManager sm;
    private final TableView<Book> table;
    private final Runnable onUpdate;

    public BookActionsPanel(LibraryService lib, SceneManager sm, TableView<Book> table, Runnable onUpdate) {
        super(8);
        this.lib = lib;
        this.sm = sm;
        this.table = table;
        this.onUpdate = onUpdate;
        getChildren().addAll(addRow(), auditRow());
    }

    private HBox addRow() {
        TextField inv = field("Инв. №"), title = field("Заглавие"), author = field("Автор");
        TextField genre = field("Жанр"), year = field("Година");
        year.setPrefWidth(70);
        ComboBox<BorrowType> type = combo(BorrowType.values(), BorrowType.HOME);
        Button add = btn("Добави книга", () -> {
            try {
                int y = Integer.parseInt(year.getText().trim());
                if (!lib.getBookService().addBook(inv.getText().trim(), title.getText().trim(),
                        author.getText().trim(), genre.getText().trim(), y, type.getValue())) {
                    sm.error("Попълнете инв. №/заглавие или номерът вече съществува.");
                    return;
                }
                inv.clear(); title.clear(); author.clear(); genre.clear(); year.clear();
                onUpdate.run();
                sm.info("Книгата е добавена.");
            } catch (NumberFormatException ex) {
                sm.error("Въведете валидна година.");
            }
        });
        return new HBox(8, inv, title, author, genre, year, type, add);
    }

    private HBox auditRow() {
        TextField reason = field("Причина (повредена / старо издание)");
        reason.setPrefWidth(260);
        return new HBox(8, new Label("Действие:"), reason,
                btn("Бракувай", () -> handleAudit(reason, false)),
                btn("Архивирай (само читалня)", () -> handleAudit(reason, true)));
    }

    private void handleAudit(TextField reason, boolean archive) {
        Book b = table.getSelectionModel().getSelectedItem();
        if (b == null) { sm.error("Изберете книга от таблицата."); return; }
        String op = lib.getCurrentUser().getUsername();
        if (archive) lib.getBookService().archiveBook(b, reason.getText().trim(), op);
        else lib.getBookService().discardBook(b, reason.getText().trim(), op);
        reason.clear();
        onUpdate.run();
        sm.info(archive ? "Архивирана за читалня." : "Книгата е бракувана.");
    }
}