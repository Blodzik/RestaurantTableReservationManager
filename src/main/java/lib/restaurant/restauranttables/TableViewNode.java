package lib.restaurant.restauranttables;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class TableViewNode extends StackPane {
    private final RestaurantTable tableModel;
    private final Rectangle rect;
    private final Label statusLabel;
    private final Label reservationLabel;
    private final Label infoBtn;

    public TableViewNode(String tableName, double x, double y) {
        this.tableModel = new RestaurantTable(tableName);

        // Setup Visuals
        this.rect = new Rectangle(160, 260, Color.LIGHTGREEN);
        rect.setArcWidth(20);
        rect.setArcHeight(20);

        Label nameLabel = new Label(tableName);
        nameLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");

        this.statusLabel = new Label("FREE");
        statusLabel.setStyle("-fx-font-size: 14; -fx-text-fill: gray;");
        statusLabel.setTranslateY(40);

        this.reservationLabel = new Label("");
        reservationLabel.setStyle("-fx-font-size: 12;");
        reservationLabel.setTranslateY(65);

        this.infoBtn = new Label("ⓘ");
        infoBtn.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 2; -fx-font-weight: bold;");
        infoBtn.setTranslateX(60);
        infoBtn.setTranslateY(-110);
        infoBtn.setVisible(true);

        // Position this StackPane
        this.setLayoutX(x);
        this.setLayoutY(y);
        this.getChildren().addAll(rect, nameLabel, statusLabel, reservationLabel, infoBtn);

        // Add Listeners
        this.setOnMouseClicked(e -> handleTableClick());
        infoBtn.setOnMouseClicked(e -> {
            e.consume();
            showInfoDialog();
        });
    }

    private void handleTableClick() {
        if (tableModel.getStatus() == TableStatus.FREE) {
            showReservationDialog();
        } else {
            showUnreserveConfirmation();
        }
    }

    private void showReservationDialog() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("New Reservation - Table " + tableModel.getName());
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField guestsField = new TextField();
        guestsField.setPromptText("e.g. 2-4");
        TextField timeField = new TextField();
        timeField.setPromptText("e.g. 19:00");
        TextField commentField = new TextField();
        TextField phoneField = new TextField();
        TextField emailField = new TextField();

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Guests:"), 0, 1);
        grid.add(guestsField, 1, 1);
        grid.add(new Label("Time:"), 0, 2);
        grid.add(timeField, 1, 2);
        grid.add(new Label("Comment:"), 0, 3);
        grid.add(commentField, 1, 3);
        grid.add(new Label("Phone:"), 0, 4);
        grid.add(phoneField, 1, 4);
        grid.add(new Label("Email:"), 0, 5);
        grid.add(emailField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        dialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                updateTableStatus(
                        nameField.getText(),
                        guestsField.getText(),
                        timeField.getText(),
                        commentField.getText(),
                        phoneField.getText(),
                        emailField.getText()
                );

                rect.setFill(Color.SALMON);
                statusLabel.setText("RESERVED");
                reservationLabel.setText(String.format("%s\n%s guests\nAt: %s",
                        tableModel.getReservationName(), tableModel.getGuests(), tableModel.getTime()));
            }
        });
    }

    private void updateTableStatus(String name, String guests, String time, String comment, String phone, String email) {
        tableModel.toggleStatus();
        tableModel.setReservationName(name);
        tableModel.setGuests(guests);
        tableModel.setTime(time);

        rect.setFill(Color.SALMON);
        statusLabel.setText("RESERVED");
        infoBtn.setVisible(true);
        reservationLabel.setText(String.format("%s\n%s guests\nAt: %s", name, guests, time));
    }

    private void showUnreserveConfirmation() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Clear reservation for " + tableModel.getReservationName() + "?");
        if (alert.showAndWait().orElse(ButtonType.NO) == ButtonType.OK) {
            tableModel.toggleStatus();
            rect.setFill(Color.LIGHTGREEN);
            statusLabel.setText("FREE");
            reservationLabel.setText("");
            infoBtn.setVisible(false);
        }
    }

    private void showInfoDialog() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Table Detail: " + tableModel.getName());
        info.setContentText("Phone: " + tableModel.getPhoneNumber() + "\nComment: " + tableModel.getComment());
        info.show();
    }
}