package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.service.LibraryService;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class SceneManager {
    private Stage stage;
    private LibraryService libraryService;

    public SceneManager(Stage stage, LibraryService libraryService) {
        this.stage = stage;
        this.libraryService = libraryService;
    }

    public Stage getStage() {
        return stage;
    }

    public LibraryService getLibraryService() {
        return libraryService;
    }

    public void showLogin() {
        LoginView loginView = new LoginView(libraryService, this);
        Scene scene = new Scene(loginView.createView(), 520, 480);
        stage.setTitle("Библиотека - Вход и регистрация");
        stage.setScene(scene);
        stage.show();
    }

    public void showDashboard() {
        DashboardView dashboardView = new DashboardView(libraryService, this);
        Scene scene = new Scene(dashboardView.createView(), 950, 620);
        stage.setTitle("Информационна система - Библиотека");
        stage.setScene(scene);
        stage.show();
    }

    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Грешка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Информация");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}