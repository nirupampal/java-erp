package com.erp.ui.splash;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;

public class SplashController implements Initializable {

    @FXML
    private ProgressBar progressBar;

    @FXML
    private Label progressLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Start the loading thread
        new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    double progress = i / 100.0;
                    final int percentage = i;
                    
                    // Update UI on JavaFX Application Thread
                    Platform.runLater(() -> {
                        progressBar.setProgress(progress);
                        progressLabel.setText("Initializing... " + percentage + "%");
                    });

                    // Control speed: 30ms * 100 = 3000ms (3 seconds)
                    Thread.sleep(30); 
                }
                
                // Once finished, close splash and open login
                Platform.runLater(this::showLoginScreen);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void showLoginScreen() {
        try {
            // 1. Load the Login FXML
            // Adjust path based on your project structure
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/login/login.fxml"));
            Parent root = loader.load();

            // 2. Create the Stage for Login
            Stage loginStage = new Stage();
            loginStage.setTitle("ERP System Login");
            loginStage.setScene(new Scene(root));
            
            // Optional: Add app icon
            // loginStage.getIcons().add(new Image(getClass().getResourceAsStream("/assets/fact_logo.png")));

            // 3. Close the Splash Stage
            Stage currentStage = (Stage) progressBar.getScene().getWindow();
            currentStage.close();

            // 4. Show Login Stage
            loginStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}