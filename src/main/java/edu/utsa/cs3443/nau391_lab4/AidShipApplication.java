package edu.utsa.cs3443.nau391_lab4;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Entry point for the GERO Aid Ship Management application.
 *
 * This class is responsible for launching the JavaFX application,
 * loading the main FXML layout, and configuring the primary stage.
 */
public class AidShipApplication extends Application {

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Initializes and displays the primary application window.
     *
     * Loads the main-screen.fxml layout, sets up the scene,
     * and configures basic window properties such as title,
     * minimum size, and screen positioning.
     *
     * @param primaryStage the main window provided by JavaFX
     * @throws Exception if the FXML file cannot be loaded
     *
     * @author Cameron Hall
     */

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                AidShipApplication.class.getResource("layouts/login-screen.fxml")
        );

        Scene scene = new Scene(loader.load(), 1400, 850);

        primaryStage.setTitle("GERO Aid Ship Management");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(850);
        primaryStage.setMinHeight(500);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }
}