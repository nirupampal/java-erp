package com.erp.ui.login;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        if ("admin".equals(user) && "hisaberp".equals(pass)) {
            loadDashboard();
        } else {
            showAlert("Login Failed", "Invalid Username or Password.");
        }
    }

    private void loadDashboard() {
        try {
            // Close the current login stage
            Stage currentStage = (Stage) usernameField.getScene().getWindow();
            currentStage.close();

            // Load Dashboard
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/dashboard/dashboard.fxml"));
            Parent root = loader.load();
            
            Stage dashboardStage = new Stage();
            dashboardStage.setTitle("ERP Dashboard - Authorized Access");
            dashboardStage.setMaximized(true); // Open full screen like a real ERP
            dashboardStage.setScene(new Scene(root));
            dashboardStage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load Dashboard.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.close();
    }
}