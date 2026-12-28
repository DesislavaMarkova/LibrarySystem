package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.enums.Role;
import group1663_1664.librarysystem.model.User;
import group1663_1664.librarysystem.service.LibraryService;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class DashboardView {
    private final LibraryService lib;
    private final SceneManager sm;

    public DashboardView(LibraryService lib, SceneManager sm) {
        this.lib = lib;
        this.sm = sm;
    }

    public Parent createView() {
        User user = lib.getCurrentUser();
        Label userLabel = new Label("Потребител: " + user.getFullName() + " | Роля: " + user.getRoleDescription());
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button logout = SceneManager.btn("Изход", () -> {
            lib.setCurrentUser(null);
            sm.showLogin();
        });

        HBox top = new HBox(10, userLabel, spacer, logout);
        top.setPadding(new Insets(10, 15, 10, 15));
        top.setAlignment(Pos.CENTER_LEFT);

        TabPane tabs = new TabPane(new BooksTabView(lib, sm).createTab());
        if (user.getRole() == Role.ADMIN || user.getRole() == Role.OPERATOR) {
            tabs.getTabs().addAll(
                    new UsersAndFormsTabView(lib, sm).createTab(),
                    new ReportsAndNotificationsTabView(lib).createTab());
        }
        return new BorderPane(tabs, top, null, null, null);
    }
}