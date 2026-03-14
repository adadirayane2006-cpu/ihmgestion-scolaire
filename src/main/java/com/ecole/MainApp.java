package com.ecole;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import com.ecole.controllers.MainController;

/**
 * Point d'entrée principal de l'application Gestion Scolaire
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        MainController controller = new MainController(primaryStage);
        controller.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
