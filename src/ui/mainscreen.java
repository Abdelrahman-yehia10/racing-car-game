package ui;

import game.Player;
import game.Race;
import game.Settings;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;    



public class mainscreen extends Application {

    public static final double MENU_WIDTH = 900;
    public static final double MENU_HEIGHT = 620;

    public static final String[] VEHICLE_TYPES = {Race.SPORTS_CAR, Race.TRUCK, Race.BIKE};

    private Stage stage;
    private Runnable onPlay;
    private Settings lastSettings;     

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setTitle("Top-Down Racing");
        stage.setResizable(false);
        setOnPlay(() -> showSelection());
        showMenu();
        stage.show();
    }

    public void setOnPlay(Runnable onPlay) {
        this.onPlay = onPlay;
    }

    public void showScene(Scene scene) {
        stage.setScene(scene);
        stage.sizeToScene();
        stage.centerOnScreen();
    }

    public Stage getStage() {
        return stage;
    }

    public void showSelection() {
        selectionscreen selection = new selectionscreen(this);
        selection.setOnStart(settings -> startRace(settings));
        showScene(selection.getScene());
    }

    private void startRace(Settings settings) {
        lastSettings = settings;
        racescreen race = new racescreen(this, settings);
        showScene(race.getScene());
        race.begin();
    }

    public void showWinner(Race race) {
        Player winner = race.getWinner();
        if (winner == null) {
            return;
        }
        new winnerscreen(this, winner.getName(), winner.getVehicle(),
                winner.getFinishTime(), () -> restart()).show();
    }

    public void restart() {
        if (lastSettings != null) {
            startRace(lastSettings);
        }
    }

    public void showMenu() {
        Label title = new Label("TOP-DOWN RACING");
        title.setFont(Font.font("System", FontWeight.BOLD, 56));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-effect: dropshadow(gaussian, #e63946, 14, 0.5, 0, 0);");

        Button playButton = menuButton("PLAY");
        playButton.setOnAction(e -> {
            if (onPlay != null) {
                onPlay.run();
            } else {
                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.initOwner(stage);
                info.setTitle("Play");
                info.setHeaderText(null);
                info.setContentText("The vehicle selection screen is not connected yet.");
                info.showAndWait();
            }
        });

        Button helpButton = menuButton("HOW TO PLAY");
        helpButton.setOnAction(e -> showHelp());

        Button exitButton = menuButton("EXIT");
        exitButton.setOnAction(e -> Platform.exit());

        Label gap = new Label();
        gap.setMinHeight(25);

        VBox center = new VBox(18, title, gap, playButton, helpButton, exitButton);
        center.setAlignment(Pos.CENTER);

        VBox root = new VBox(checkeredStrip(), center, checkeredStrip());
        root.setAlignment(Pos.CENTER);
        VBox.setVgrow(center, Priority.ALWAYS);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #12151c, #262c3a);");

        showScene(new Scene(root, MENU_WIDTH, MENU_HEIGHT));
    }

    private Button menuButton(String text) {
        String normal = "-fx-background-color: #e63946; -fx-text-fill: white; -fx-background-radius: 8;";
        String hover = "-fx-background-color: #ff5a67; -fx-text-fill: white; -fx-background-radius: 8;";
        Button b = new Button(text);
        b.setPrefWidth(280);
        b.setPrefHeight(48);
        b.setFont(Font.font("System", FontWeight.BOLD, 20));
        b.setStyle(normal);
        b.setOnMouseEntered(e -> b.setStyle(hover));
        b.setOnMouseExited(e -> b.setStyle(normal));
        return b;
    }

    private HBox checkeredStrip() {
        HBox strip = new HBox();
        int squares = (int) (MENU_WIDTH / 30) + 1;
        for (int i = 0; i < squares; i++) {
            Rectangle r = new Rectangle(30, 30);
            r.setFill(i % 2 == 0 ? Color.WHITE : Color.BLACK);
            strip.getChildren().add(r);
        }
        strip.setMaxHeight(30);
        strip.setPadding(Insets.EMPTY);
        return strip;
    }

    private void showHelp() {
        Alert help = new Alert(Alert.AlertType.INFORMATION);
        help.initOwner(stage);
        help.setTitle("How to Play");
        help.setHeaderText("Race around the track. First to finish all laps wins!");
        help.setContentText(
                "Player 1:  W = accelerate,  S = brake,  A / D = steer\n"
              + "Player 2:  Up = accelerate,  Down = brake,  Left / Right = steer\n\n"
              + "Pass the checkpoints in order to count a lap.\n");
        help.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}