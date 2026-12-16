package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


public class winnerscreen {

    private final Stage popup = new Stage();

    public winnerscreen(mainscreen app, String winnerName, String vehicleName,
                        double totalTimeSeconds, Runnable onRestart) {

        Label heading = new Label("RACE FINISHED");
        heading.setFont(Font.font("System", FontWeight.BOLD, 26));

        Label winnerLabel = new Label("Winner: " + winnerName + "  (" + vehicleName + ")");
        winnerLabel.setFont(Font.font("System", FontWeight.BOLD, 20));

        Label timeLabel = new Label("Total time: " + hud.formatTime(totalTimeSeconds));
        timeLabel.setFont(Font.font("System", 16));

        Button restart = new Button("Restart");
        restart.setPrefWidth(130);
        restart.setOnAction(e -> {
            popup.close();
            if (onRestart != null) {
                onRestart.run();
            }
        });

        Button menu = new Button("Back to Menu");
        menu.setPrefWidth(130);
        menu.setOnAction(e -> {
            popup.close();
            app.showMenu();
        });

        HBox buttons = new HBox(15, restart, menu);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(16, heading, winnerLabel, timeLabel, buttons);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        popup.initOwner(app.getStage());
        popup.initModality(Modality.WINDOW_MODAL);
        popup.initStyle(StageStyle.UTILITY);
        popup.setTitle("Result");
        popup.setScene(new Scene(root, 420, 260));
        popup.setOnCloseRequest(e -> app.showMenu());     
    }

    public void show() {
        popup.show();
    }
}