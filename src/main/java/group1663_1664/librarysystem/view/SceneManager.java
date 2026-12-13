package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.service.LibraryService;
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