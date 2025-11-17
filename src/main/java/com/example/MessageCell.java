package com.example;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import java.time.format.DateTimeFormatter;

public class MessageCell extends ListCell<NtfyMessageDto> {

    private final HBox hBox = new HBox();
    private final VBox vBox = new VBox();

    private final Text messageText = new Text();
    private final Text timeText = new Text();

    private static final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    public MessageCell() {
        super();
        vBox.getChildren().addAll(messageText, timeText);
        hBox.getChildren().add(vBox);

        hBox.setStyle("-fx-padding: 5; -fx-alignment: top-left;");
        vBox.setStyle("-fx-background-color: lightblue; -fx-padding: 5; -fx-background-radius: 10;");
        messageText.setWrappingWidth(200); // max width for bubble
        timeText.setStyle("-fx-font-size: 10px; -fx-text-fill: gray;");
    }

    @Override
    protected void updateItem(NtfyMessageDto item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
        } else {
            messageText.setText(item.message());
            timeText.setText(item.getLocalTime().format(timeFormatter));
            setGraphic(hBox);
        }
    }
}