package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.service.LibraryService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.util.function.Function;

public class SceneManager {
    private final Stage stage;
    private final LibraryService lib;

    public SceneManager(Stage stage, LibraryService lib) {
        this.stage = stage;
        this.lib = lib;
    }

    public void showLogin() {
        stage.setTitle("Библиотека - Вход и регистрация");
        stage.setScene(new Scene(new LoginView(lib, this).createView(), 520, 480));
        stage.show();
    }

    public void showDashboard() {
        stage.setTitle("Информационна система - Библиотека");
        stage.setScene(new Scene(new DashboardView(lib, this).createView(), 950, 620));
        stage.show();
    }

    public void info(String msg) { alert(Alert.AlertType.INFORMATION, "Информация", msg); }
    public void error(String msg) { alert(Alert.AlertType.ERROR, "Грешка", msg); }

    private void alert(Alert.AlertType type, String title, String msg) {
        Alert a = new Alert(type, msg, ButtonType.OK);
        a.setTitle(title);
        a.setHeaderText(null);
        a.showAndWait();
    }

    public static <T> TableColumn<T, String> col(String title, Function<T, Object> getter) {
        TableColumn<T, String> c = new TableColumn<>(title);
        c.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(getter.apply(cell.getValue()))));
        return c;
    }

    public static TextField field(String prompt) {
        TextField f = new TextField();
        f.setPromptText(prompt);
        return f;
    }

    public static Button btn(String text, Runnable action) {
        Button b = new Button(text);
        b.setOnAction(e -> action.run());
        return b;
    }

    public static <T> ComboBox<T> combo(T[] values, T initial) {
        ComboBox<T> cb = new ComboBox<>(FXCollections.observableArrayList(values));
        cb.setValue(initial);
        return cb;
    }
}