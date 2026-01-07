package com.erp.ui.dashboard;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private TableView<?> transactionTable;

    @FXML
    public void initialize() {
        // Initialize table data here later
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            // Get current stage from the event source
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            // Load Login Screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/login/login.fxml"));
            Parent root = loader.load();
            
            Stage loginStage = new Stage();
            loginStage.setTitle("ERP Login");
            loginStage.setScene(new Scene(root));
            loginStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}