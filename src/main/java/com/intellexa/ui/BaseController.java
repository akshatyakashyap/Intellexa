package com.intellexa.ui;

import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public abstract class BaseController implements Initializable {

    protected void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
