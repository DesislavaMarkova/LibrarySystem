package group1663_1664.librarysystem;

import group1663_1664.librarysystem.service.LibraryService;
import group1663_1664.librarysystem.view.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class LibraryApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        LibraryService libraryService = new LibraryService();
        SceneManager sceneManager = new SceneManager(primaryStage, libraryService);
        sceneManager.showLogin();
    }
}