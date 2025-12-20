package com.intellexa.ui;

import com.intellexa.database.DatabaseManager;
import com.intellexa.logic.Brain;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ChatController extends BaseController {

    @FXML
    private ListView<String> chatListView;

    @FXML
    private TextField inputField;

    private Brain brain;
    private DatabaseManager dbManager;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        brain = new Brain();
        dbManager = DatabaseManager.getInstance();
        loadHistory();
    }

    private void loadHistory() {
        Task<List<String>> task = new Task<>() {
            @Override
            protected List<String> call() throws Exception {
                return dbManager.getHistory();
            }
        };

        task.setOnSucceeded(event -> {
            chatListView.getItems().addAll(task.getValue());
            chatListView.scrollTo(chatListView.getItems().size() - 1);
        });

        task.setOnFailed(event -> {
            showAlert("Error", "Failed to load chat history.", Alert.AlertType.ERROR);
        });

        new Thread(task).start();
    }

    @FXML
    private void handleSendMessage() {
        String input = inputField.getText();

        // Validation
        if (input == null || input.trim().isEmpty()) {
            return;
        }

        // Add user message to UI immediately
        String userMessageDisplay = "You: " + input;
        chatListView.getItems().add(userMessageDisplay);
        inputField.clear();

        // Process logic
        String response = brain.processInput(input);
        String botMessageDisplay = "Intellexa: " + response;
        chatListView.getItems().add(botMessageDisplay);
        chatListView.scrollTo(chatListView.getItems().size() - 1);

        // Save to DB in background
        saveMessageInBackground("You", input);
        saveMessageInBackground("Intellexa", response);
    }

    private void saveMessageInBackground(String sender, String content) {
        Task<Void> task = new Task<>() {
            @Override
            protected Void call() throws Exception {
                dbManager.saveMessage(sender, content);
                return null;
            }
        };

        task.setOnFailed(event -> {
            showAlert("Error", "Failed to save message to database.", Alert.AlertType.ERROR);
            event.getSource().getException().printStackTrace();
        });

        new Thread(task).start();
    }
}
