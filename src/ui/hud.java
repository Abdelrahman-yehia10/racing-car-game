package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.util.Locale;

public class hud extends HBox {

    private final PlayerPanel panel1 = new PlayerPanel(Color.web("#ff5a67"), "#ff5a67");
    private final PlayerPanel panel2 = new PlayerPanel(Color.web("#4da3ff"), "#4da3ff");
    private final Label timeLabel = new Label("00:00.00");

    public hud() {
        timeLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 30));
        timeLabel.setTextFill(Color.WHITE);
        timeLabel.setPadding(new Insets(6, 26, 6, 26));
        timeLabel.setStyle("-fx-background-color: rgba(255,255,255,0.08); -fx-background-radius: 20;"
                + "-fx-border-color: #e63946; -fx-border-radius: 20; -fx-border-width: 2;"
                + "-fx-effect: dropshadow(gaussian, #e63946, 12, 0.35, 0, 0);");

        Region spacerLeft = new Region();
        Region spacerRight = new Region();
        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        setAlignment(Pos.CENTER);
        setPadding(new Insets(10, 20, 10, 20));
        setStyle("-fx-background-color: linear-gradient(to bottom, #12151c, #20262f);"
                + "-fx-border-color: #e63946; -fx-border-width: 0 0 3 0;");
        getChildren().addAll(panel1, spacerLeft, timeLabel, spacerRight, panel2);
    }

    public void updatePlayer1(String playerName, String vehicleName, int lap, int totalLaps,
                              double speed, String status) {
        panel1.update(playerName, vehicleName, lap, totalLaps, speed, status);
    }

    public void updatePlayer2(String playerName, String vehicleName, int lap, int totalLaps,
                              double speed, String status) {
        panel2.update(playerName, vehicleName, lap, totalLaps, speed, status);
    }

    public void updateTime(double seconds) {
        timeLabel.setText(formatTime(seconds));
    }

    public static String formatTime(double seconds) {
        int minutes = (int) (seconds / 60);
        double rest = seconds - minutes * 60;
        return String.format(Locale.US, "%02d:%05.2f", minutes, rest);
    }

    private static class PlayerPanel extends VBox {
        private final Label nameLabel = new Label();
        private final Label lapLabel = new Label();
        private final Label speedLabel = new Label();
        private final Label statusLabel = new Label();

        PlayerPanel(Color color, String hex) {
            super(2);
            nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
            nameLabel.setTextFill(color);
            lapLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
            lapLabel.setTextFill(Color.WHITE);
            speedLabel.setFont(Font.font("System", 14));
            speedLabel.setTextFill(Color.web("#c9d1df"));
            statusLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
            statusLabel.setMinHeight(18);
            getChildren().addAll(nameLabel, lapLabel, speedLabel, statusLabel);
            setMinWidth(250);
            setPadding(new Insets(8, 16, 8, 16));
            setStyle("-fx-background-color: rgba(255,255,255,0.07); -fx-background-radius: 12;"
                    + "-fx-border-color: " + hex + "; -fx-border-radius: 12; -fx-border-width: 0 0 0 5;");
        }

        void update(String playerName, String vehicleName, int lap, int totalLaps,
                    double speed, String status) {
            nameLabel.setText(playerName + "  -  " + vehicleName);
            lapLabel.setText("Lap " + Math.min(lap, totalLaps) + "/" + totalLaps);
            speedLabel.setText("Speed: " + Math.round(speed));
            statusLabel.setText(status);
            if ("BOOST!".equals(status)) {
                statusLabel.setTextFill(Color.GOLD);
            } else if ("OBSTACLE!".equals(status)) {
                statusLabel.setTextFill(Color.web("#ff5a67"));
            } else {
                statusLabel.setTextFill(Color.CYAN);
            }
        }
    }
}