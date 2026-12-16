package ui;

import game.Race;
import game.Settings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import vechile.vehicle;


public class selectionscreen {

    public interface startlistener {
        void onStart(Settings settings);
    }

    private static final String[] STAT_NAMES = {"Top speed", "Acceleration", "Handling"};
    private static final int[] LAP_OPTIONS = {1, 3, 5};

    private static final String RED = "#e63946";
    private static final String BUTTON_NORMAL =
            "-fx-background-color: " + RED + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand;";
    private static final String BUTTON_HOVER =
            "-fx-background-color: #ff5a67; -fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand;";

    private final mainscreen app;
    private final Scene scene;
    private final ComboBox<String> player1Box = new ComboBox<>();
    private final ComboBox<String> player2Box = new ComboBox<>();
    private final TextField player1Name = new TextField();
    private final TextField player2Name = new TextField();
    private final ToggleGroup lapsGroup = new ToggleGroup();
    private final double[] maxStat = new double[3];   
    private startlistener onStart;

    public selectionscreen(mainscreen app) {
        this.app = app;
        computeMaxStats();

        Label title = label("CHOOSE YOUR VEHICLES", 36, true, Color.WHITE);
        title.setStyle("-fx-effect: dropshadow(gaussian, " + RED + ", 14, 0.5, 0, 0);");

        HBox cards = new HBox(30,
                buildCard("PLAYER 1", Color.web("#ff5a67"), player1Name, player1Box),
                buildCard("PLAYER 2", Color.web("#4da3ff"), player2Name, player2Box));
        cards.setAlignment(Pos.CENTER);

        HBox lapsRow = buildLapsRow();

        Button startButton = button("START RACE", 280, 50, 20);
        startButton.setOnAction(e -> startRace());

        Button backButton = button("BACK", 160, 38, 15);
        backButton.setOnAction(e -> app.showMenu());

        VBox root = new VBox(20, title, cards, lapsRow, startButton, backButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #12151c, #262c3a);");

        scene = new Scene(root, mainscreen.MENU_WIDTH, mainscreen.MENU_HEIGHT);
    }

    public Scene getScene() {
        return scene;
    }

    public void setOnStart(startlistener onStart) {
        this.onStart = onStart;
    }


    private void startRace() {
        int laps = (Integer) lapsGroup.getSelectedToggle().getUserData();

        Settings settings = new Settings();
        settings.setName(1, player1Name.getText().trim());  
        settings.setName(2, player2Name.getText().trim());
        settings.setVehicle(1, player1Box.getValue());
        settings.setVehicle(2, player2Box.getValue());
        settings.setLapCount(laps);

        if (!settings.isReady()) {
            Alert warning = new Alert(Alert.AlertType.WARNING);
            warning.initOwner(app.getStage());
            warning.setHeaderText(null);
            warning.setContentText("Both players must choose a vehicle and the number of laps.");
            warning.showAndWait();
            return;
        }

        if (onStart != null) {
            onStart.onStart(settings);
        }
    }

    private VBox buildCard(String titleText, Color accent, TextField nameField, ComboBox<String> box) {
        Label title = label(titleText, 18, true, accent);

        nameField.setPromptText(titleText.substring(0, 1) + titleText.substring(1).toLowerCase() + " - type your name");
        nameField.setPrefWidth(220);
        nameField.setFont(Font.font("System", FontWeight.BOLD, 15));
        nameField.setStyle("-fx-background-color: rgba(255,255,255,0.12); -fx-text-fill: white;"
                + "-fx-prompt-text-fill: #8f98aa; -fx-background-radius: 8;"
                + "-fx-border-color: rgba(255,255,255,0.35); -fx-border-radius: 8;");
        nameField.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.length() > 12) {            
                nameField.setText(oldText);
            }
        });

        box.getItems().addAll(mainscreen.VEHICLE_TYPES);
        box.getSelectionModel().selectFirst();
        box.setPrefWidth(220);

        Label vehicleName = label("", 26, true, Color.WHITE);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        ProgressBar[] bars = new ProgressBar[3];
        Label[] values = new Label[3];
        for (int i = 0; i < 3; i++) {
            bars[i] = new ProgressBar(0);
            bars[i].setPrefWidth(170);
            bars[i].setStyle("-fx-accent: " + RED + ";");
            values[i] = label("", 14, false, Color.web("#c9d1df"));
            grid.add(label(STAT_NAMES[i], 14, false, Color.web("#c9d1df")), 0, i);
            grid.add(bars[i], 1, i);
            grid.add(values[i], 2, i);
        }

        Runnable refresh = () -> {
            String type = box.getValue();
            double[] stats = statsOf(type);
            vehicleName.setText(type);
            for (int i = 0; i < 3; i++) {
                bars[i].setProgress(stats[i] / maxStat[i]);
                values[i].setText(String.format("%.0f", stats[i]));
            }
        };
        box.valueProperty().addListener((obs, oldValue, newValue) -> refresh.run());
        refresh.run();

        VBox card = new VBox(14, title, nameField, box, vehicleName, grid);
        card.setPadding(new Insets(22));
        card.setPrefWidth(390);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.07); -fx-background-radius: 12;"
                + "-fx-border-color: rgba(255,255,255,0.25); -fx-border-radius: 12;");
        return card;
    }

    private HBox buildLapsRow() {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER);
        row.getChildren().add(label("LAPS:", 18, true, Color.WHITE));

        for (int laps : LAP_OPTIONS) {
            ToggleButton b = new ToggleButton(String.valueOf(laps));
            b.setUserData(laps);
            b.setToggleGroup(lapsGroup);
            b.setPrefSize(56, 38);
            b.setFont(Font.font("System", FontWeight.BOLD, 16));
            styleLapButton(b);
            b.selectedProperty().addListener((obs, was, selected) -> styleLapButton(b));
            if (laps == 3) {
                b.setSelected(true);
            }
            row.getChildren().add(b);
        }

        lapsGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == null && oldToggle != null) {
                oldToggle.setSelected(true);
            }
        });
        return row;
    }

    private void styleLapButton(ToggleButton b) {
        if (b.isSelected()) {
            b.setStyle("-fx-background-color: " + RED + "; -fx-text-fill: white;"
                    + "-fx-background-radius: 8; -fx-cursor: hand;");
        } else {
            b.setStyle("-fx-background-color: rgba(255,255,255,0.10); -fx-text-fill: white;"
                    + "-fx-background-radius: 8; -fx-border-radius: 8;"
                    + "-fx-border-color: rgba(255,255,255,0.4); -fx-cursor: hand;");
        }
    }

    private double[] statsOf(String type) {
        vehicle v = Race.createVehicle(type);
        return new double[]{v.getMaxSpeed(), v.getAcceleration(), v.getHandling()};
    }

    private void computeMaxStats() {
        for (String type : mainscreen.VEHICLE_TYPES) {
            double[] stats = statsOf(type);
            for (int i = 0; i < 3; i++) {
                maxStat[i] = Math.max(maxStat[i], stats[i]);
            }
        }
        for (int i = 0; i < 3; i++) {
            if (maxStat[i] <= 0) {
                maxStat[i] = 1;
            }
        }
    }

    private Label label(String text, int size, boolean bold, Color color) {
        Label l = new Label(text);
        l.setFont(Font.font("System", bold ? FontWeight.BOLD : FontWeight.NORMAL, size));
        l.setTextFill(color);
        return l;
    }

    private Button button(String text, double width, double height, int fontSize) {
        Button b = new Button(text);
        b.setPrefSize(width, height);
        b.setFont(Font.font("System", FontWeight.BOLD, fontSize));
        b.setStyle(BUTTON_NORMAL);
        b.setOnMouseEntered(e -> b.setStyle(BUTTON_HOVER));
        b.setOnMouseExited(e -> b.setStyle(BUTTON_NORMAL));
        return b;
    }
}