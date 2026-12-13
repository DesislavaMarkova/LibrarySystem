package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.model.User;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class DashboardView {
    private LibraryService libraryService;
    private SceneManager sceneManager;

    public DashboardView(LibraryService libraryService, SceneManager sceneManager) {
        this.libraryService = libraryService;
        this.sceneManager = sceneManager;
    }

    public Parent createView() {
        BorderPane root = new BorderPane();

        User currentUser = libraryService.getCurrentUser();
        Label userLabel = new Label("Потребител: " + currentUser.getFullName() + " | Роля: " + currentUser.getRoleDescription());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("Изход");
        logoutBtn.setOnAction(e -> {
            libraryService.setCurrentUser(null);
            sceneManager.showLogin();
        });

        HBox topBar = new HBox(10, userLabel, spacer, logoutBtn);
        topBar.setPadding(new Insets(10, 15, 10, 15));
        topBar.setAlignment(Pos.CENTER_LEFT);
        root.setTop(topBar);

        TabPane tabPane = new TabPane();
        BooksTabView booksTab = new BooksTabView(libraryService, sceneManager);
        tabPane.getTabs().add(booksTab.createTab());

        if (currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.OPERATOR) {
            UsersAndFormsTabView usersTab = new UsersAndFormsTabView(libraryService, sceneManager);
            ReportsAndNotificationsTabView reportsTab = new ReportsAndNotificationsTabView(libraryService);
            tabPane.getTabs().addAll(usersTab.createTab(), reportsTab.createTab());
        }

        root.setCenter(tabPane);
        return root;
    }
}