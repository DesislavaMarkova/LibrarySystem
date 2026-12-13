package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;

public class UsersAndFormsTabView {
    private LibraryService libraryService;
    private SceneManager sceneManager;
    private FormsApprovalPanel formsPanel;
    private ReadersManagementPanel readersPanel;

    public UsersAndFormsTabView(LibraryService libraryService, SceneManager sceneManager) {
        this.libraryService = libraryService;
        this.sceneManager = sceneManager;
    }

    public Tab createTab() {
        Tab tab = new Tab("Потребители и формуляри");
        tab.setClosable(false);

        VBox root = new VBox(12);
        root.setPadding(new Insets(15));

        if (libraryService.getCurrentUser().getRole() == Role.ADMIN) {
            root.getChildren().addAll(new Label("Създаване на нов оператор:"), new CreateOperatorPanel(libraryService, sceneManager));
        }

        formsPanel = new FormsApprovalPanel(libraryService, sceneManager, this::refresh);
        readersPanel = new ReadersManagementPanel(libraryService, sceneManager);
        root.getChildren().addAll(formsPanel, readersPanel);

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
        formsPanel.refresh();
        readersPanel.refresh();
    }
}