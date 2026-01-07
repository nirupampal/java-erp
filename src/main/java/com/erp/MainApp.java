package com.erp;

import java.io.IOException;
import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // 1. Define the FXML location explicitly
            URL fxmlLocation = getClass().getResource("/ui/splash/splash.fxml");

            // Debug check: Verify the file exists before loading
            if (fxmlLocation == null) {
                System.err.println("CRITICAL ERROR: Could not find file '/ui/splash/splash.fxml'");
                System.err.println("Please check your 'src/main/resources' folder structure.");
                System.exit(1);
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Parent root = loader.load();

            // 2. Configure the Stage
            // Remove OS borders (Close/Minimize buttons) for the splash screen look
            primaryStage.initStyle(StageStyle.UNDECORATED);

            // Set the Application Icon (matches your logo)
            // This ensures the icon in the taskbar is correct
            URL iconLocation = getClass().getResource("/assets/fact_logo.png");
            if (iconLocation != null) {
                primaryStage.getIcons().add(new Image(iconLocation.toString()));
            }

            // 3. Show the Stage
            primaryStage.setScene(new Scene(root));
            primaryStage.centerOnScreen(); // Ensure it pops up in the middle
            primaryStage.show();

        } catch (IOException e) {
            System.err.println("Error loading the Splash Screen:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}