package ui;

import game.Player;
import game.Race;
import game.Settings;
import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.transform.Scale;
import javafx.stage.Screen;
import track.track;
import vechile.vehicle;
import java.util.HashSet;
import java.util.Set;

public class racescreen {

    private static final double COUNTDOWN_SECONDS = 3.0;
    private static final double GO_VISIBLE_SECONDS = 0.8;
    private static final double MAX_DT = 0.05;

    private final mainscreen app;
    private final Race race;
    private final Scene scene;

    private final Set<KeyCode> keys = new HashSet<>();

    private final trackview trackView;
    private final vehicleview view1;
    private final vehicleview view2;
    private final hud hudPanel = new hud();
    private final Label countdownLabel;
    private final AnimationTimer timer;

    private long lastNanos = 0;
    private double countdownTime = 0;
    private double goTime = 0;
    private boolean raceStarted = false;
    private boolean finished = false;

    public racescreen(mainscreen app, Settings settings) {
        this.app = app;
        this.race = settings.getRace();
        race.prepare();

        trackView = new trackview(race.getTrack());
        view1 = new vehicleview(Color.CRIMSON, race.getPlayer1().getCar().getName());
        view2 = new vehicleview(Color.DODGERBLUE, race.getPlayer2().getCar().getName());

        double worldWidth = track.WIDTH;
        double worldHeight = track.HEIGHT;

        Pane world = new Pane(trackView, view1, view2);
        world.setMinSize(worldWidth, worldHeight);
        world.setPrefSize(worldWidth, worldHeight);
        world.setMaxSize(worldWidth, worldHeight);

        Rectangle2D screen = Screen.getPrimary().getVisualBounds();

        double scale = Math.min(1.0,
                Math.min((screen.getWidth() - 40) / worldWidth,
                        (screen.getHeight() - 210) / worldHeight));

        world.getTransforms().add(new Scale(scale, scale, 0, 0));

        Group scaledWorld = new Group(world);
        scaledWorld.setEffect(new DropShadow(30, Color.rgb(230, 57, 70, 0.35)));

        countdownLabel = new Label("3");
        countdownLabel.setFont(Font.font("System", FontWeight.BOLD, 150));
        countdownLabel.setTextFill(Color.WHITE);
        countdownLabel.setStyle("-fx-effect: dropshadow(gaussian, #e63946, 28, 0.7, 0, 0);");

        StackPane center = new StackPane(scaledWorld, countdownLabel);
        center.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setTop(hudPanel);
        root.setCenter(center);

        Label hint = new Label("PLAYER 1:  W A S D        PLAYER 2:  ARROW KEYS        ESC:  MENU");
        hint.setFont(Font.font("System", FontWeight.BOLD, 12));
        hint.setTextFill(Color.web("#8f98aa"));

        StackPane footer = new StackPane(hint);
        footer.setPadding(new javafx.geometry.Insets(6));

        root.setBottom(footer);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #12151c, #262c3a);");

        scene = new Scene(root);

        scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                stop();
                app.showMenu();
            } else {
                keys.add(e.getCode());
            }

            e.consume();
        });

        scene.addEventFilter(KeyEvent.KEY_RELEASED, e -> {
            keys.remove(e.getCode());
            e.consume();
        });

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                tick(now);
            }
        };

        refresh();
    }

    public Scene getScene() {
        return scene;
    }

    public void begin() {
        timer.start();
    }

    public void stop() {
        timer.stop();
        keys.clear();
    }

    private void tick(long now) {
        if (lastNanos == 0) {
            lastNanos = now;
            return;
        }

        double dt = Math.min((now - lastNanos) / 1_000_000_000.0, MAX_DT);
        lastNanos = now;

        if (!raceStarted) {
            countdownTime += dt;

            if (countdownTime >= COUNTDOWN_SECONDS) {
                raceStarted = true;
                race.start();

                countdownLabel.setText("GO!");
                countdownLabel.setTextFill(Color.web("#2ecc71"));

                countdownLabel.setStyle(
                        "-fx-effect: dropshadow(gaussian, #2ecc71, 28, 0.7, 0, 0);");

            } else {
                countdownLabel.setText(
                        String.valueOf((int) Math.ceil(COUNTDOWN_SECONDS - countdownTime)));
            }

        } else {
            goTime += dt;

            if (goTime > GO_VISIBLE_SECONDS) {
                countdownLabel.setVisible(false);
            }

            sendControls();
            race.update(dt);
        }

        refresh();

        if (race.isFinished() && !finished) {
            finished = true;
            stop();
            app.showWinner(race);
        }
    }

    private void sendControls() {
        race.setControls(1,
                keys.contains(KeyCode.W), keys.contains(KeyCode.S),
                keys.contains(KeyCode.A), keys.contains(KeyCode.D));

        race.setControls(2,
                keys.contains(KeyCode.UP), keys.contains(KeyCode.DOWN),
                keys.contains(KeyCode.LEFT), keys.contains(KeyCode.RIGHT));
    }

    private void refresh() {
        Player p1 = race.getPlayer1();
        Player p2 = race.getPlayer2();

        trackView.update();
        view1.update(p1.getCar());
        view2.update(p2.getCar());

        hudPanel.updatePlayer1(p1.getName(), p1.getCar().getName(),
                p1.getLapsCompleted() + 1, race.getTotalLaps(),
                p1.getCar().getSpeed(), status(p1.getCar()));

        hudPanel.updatePlayer2(p2.getName(), p2.getCar().getName(),
                p2.getLapsCompleted() + 1, race.getTotalLaps(),
                p2.getCar().getSpeed(), status(p2.getCar()));

        hudPanel.updateTime(race.getElapsedTime());
    }

    private String status(vehicle v) {
        if (v.isBoosted()) {
            return "BOOST!";
        }

        if (v.isSteeringLocked()) {
            return "SLIPPING!";
        }

        return "";
    }
}