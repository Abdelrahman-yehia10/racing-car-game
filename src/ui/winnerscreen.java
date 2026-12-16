package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class winnerscreen {

    private static final String BUTTON_NORMAL =
            "-fx-background-color: #e63946; -fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand;";

    private static final String BUTTON_HOVER =
            "-fx-background-color: #ff5a67; -fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand;";

    private final Stage popup = new Stage();

    public winnerscreen(mainscreen app, String winnerName, String vehicleName,
                        double totalTimeSeconds, Runnable onRestart) {

        Label heading = new Label("RACE FINISHED");
        heading.setFont(Font.font("System", FontWeight.BOLD, 30));
        heading.setTextFill(Color.WHITE);
        heading.setStyle("-fx-effect: dropshadow(gaussian, #e63946, 14, 0.5, 0, 0);");

        Label winnerTag = new Label("WINNER");
        winnerTag.setFont(Font.font("System", FontWeight.BOLD, 16));
        winnerTag.setTextFill(Color.GOLD);

        Label winnerLabel = new Label(winnerName);
        winnerLabel.setFont(Font.font("System", FontWeight.BOLD, 38));
        winnerLabel.setTextFill(Color.WHITE);
        winnerLabel.setStyle("-fx-effect: dropshadow(gaussian, gold, 12, 0.4, 0, 0);");

        Label vehicleLabel = new Label(vehicleName);
        vehicleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        vehicleLabel.setTextFill(Color.web("#c9d1df"));

        Label timeLabel = new Label("Total time:  " + hud.formatTime(totalTimeSeconds));
        timeLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 20));
        timeLabel.setTextFill(Color.WHITE);
        timeLabel.setPadding(new Insets(6, 22, 6, 22));

        timeLabel.setStyle("-fx-background-color: rgba(255,255,255,0.08); -fx-background-radius: 20;"
                + "-fx-border-color: rgba(255,255,255,0.3); -fx-border-radius: 20;");

        Button restart = button("RESTART");

        restart.setOnAction(e -> {
            popup.close();

            if (onRestart != null) {
                onRestart.run();
            }
        });

        Button menu = button("BACK TO MENU");

        menu.setOnAction(e -> {
            popup.close();
            app.showMenu();
        });

        HBox buttons = new HBox(16, restart, menu);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(10, heading, winnerTag, winnerLabel,
                vehicleLabel, timeLabel, buttons);

        VBox.setMargin(timeLabel, new Insets(8, 0, 10, 0));

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(28));

        root.setStyle("-fx-background-color: linear-gradient(to bottom, #12151c, #262c3a);"
                + "-fx-background-radius: 18; -fx-border-color: #e63946; -fx-border-width: 3;"
                + "-fx-border-radius: 18;");

        Scene scene = new Scene(root, 520, 380);
        scene.setFill(Color.TRANSPARENT);

        popup.initOwner(app.getStage());
        popup.initModality(Modality.WINDOW_MODAL);
        popup.initStyle(StageStyle.TRANSPARENT);
        popup.setTitle("Result");
        popup.setScene(scene);
    }

    public void show() {
        popup.show();
    }

    private Button button(String text) {
        Button b = new Button(text);

        b.setPrefSize(170, 42);
        b.setFont(Font.font("System", FontWeight.BOLD, 15));
        b.setStyle(BUTTON_NORMAL);

        b.setOnMouseEntered(e -> b.setStyle(BUTTON_HOVER));
        b.setOnMouseExited(e -> b.setStyle(BUTTON_NORMAL));

        return b;
    }
}