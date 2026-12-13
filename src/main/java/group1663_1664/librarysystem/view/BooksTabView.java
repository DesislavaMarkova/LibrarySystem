package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;

public class BooksTabView {
    private LibraryService libraryService;
    private SceneManager sceneManager;
    private BookCatalogTable bookTable;
    private BorrowReturnPanel borrowReturnPanel;

    public BooksTabView(LibraryService libraryService, SceneManager sceneManager) {
        this.libraryService = libraryService;
        this.sceneManager = sceneManager;
    }

    public Tab createTab() {
        Tab tab = new Tab("Книги и заемане");
        tab.setClosable(false);

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        bookTable = new BookCatalogTable();
        root.getChildren().addAll(new Label("Каталог с книги:"), bookTable);

        Role role = libraryService.getCurrentUser().getRole();
        if (role == Role.ADMIN || role == Role.OPERATOR) {
            borrowReturnPanel = new BorrowReturnPanel(libraryService, sceneManager, bookTable, this::refresh);
            AddBookPanel addBookPanel = new AddBookPanel(libraryService, sceneManager, this::refresh);
            BookAuditPanel auditPanel = new BookAuditPanel(libraryService, sceneManager, bookTable, this::refresh);
            root.getChildren().addAll(addBookPanel, borrowReturnPanel, auditPanel);
        } else {
            root.getChildren().add(new ReaderBorrowsPanel(libraryService));
        }

        refresh();
        tab.setOnSelectionChanged(e -> {
            if (tab.isSelected()) {
                refresh();
            }
        });
        tab.setContent(root);
        return tab;
    }

    public void refresh() {
        bookTable.updateItems(libraryService.getData().getBooks());
        if (borrowReturnPanel != null) {
            borrowReturnPanel.refresh();
        }
    }
}