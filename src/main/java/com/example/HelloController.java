package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HelloController {

    private final HelloModel model = new HelloModel(new NtfyConnectionImpl());

    @FXML
    private ListView<NtfyMessageDto> messageView;

    @FXML
    private Label messageLabel;

    @FXML
    private TextField messageInput;

    @FXML
    private void initialize() {
        if (messageLabel != null) {
            messageLabel.setText(model.getGreeting());
        }

        messageView.setItems(model.getMessages());

        // Set the custom chat bubble cell
        messageView.setCellFactory(listView -> new MessageCell());
    }

    @FXML
    public void sendMessage(ActionEvent actionEvent) {
        String message = messageInput.getText();
        if (message != null && !message.isBlank()) {
            model.setMessageToSend(message);
            model.sendMessage();
            messageInput.clear();
        }
    }
}