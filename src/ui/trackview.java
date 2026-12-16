package ui;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import track.boost;
import track.checkpoint;
import track.objectsintrack;
import track.obstacle;
import track.oilspill;
import track.track;
import java.util.LinkedHashMap;
import java.util.Map;

public class trackview extends Pane {

    private static final boolean SHOW_CHECKPOINTS = true;

    private final Map<objectsintrack, Node> objectNodes = new LinkedHashMap<>();

    public trackview(track t) {
        setMinSize(track.WIDTH, track.HEIGHT);
        setPrefSize(track.WIDTH, track.HEIGHT);
        setMaxSize(track.WIDTH, track.HEIGHT);

        Rectangle grass = new Rectangle(track.WIDTH, track.HEIGHT, grassGradient());
        getChildren().add(grass);

        for (int x = 0; x < track.WIDTH; x += 80) {
            Rectangle stripe = new Rectangle(x, 0, 40, track.HEIGHT);
            stripe.setFill(Color.rgb(255, 255, 255, 0.04));
            getChildren().add(stripe);
        }

        Rectangle road = new Rectangle(track.BORDER, track.BORDER,
                track.WIDTH - 2 * track.BORDER, track.HEIGHT - 2 * track.BORDER);

        road.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#3a3f4b")), new Stop(1, Color.web("#262a33"))));

        road.setEffect(new DropShadow(18, Color.rgb(0, 0, 0, 0.6)));
        getChildren().add(road);

        double midLeft = (track.BORDER + track.GRASS_X) / 2;
        double midTop = (track.BORDER + track.GRASS_Y) / 2;
        double midRight = (track.WIDTH - track.BORDER + track.GRASS_X + track.GRASS_WIDTH) / 2;
        double midBottom = (track.HEIGHT - track.BORDER + track.GRASS_Y + track.GRASS_HEIGHT) / 2;

        Rectangle centerLine = new Rectangle(midLeft, midTop, midRight - midLeft, midBottom - midTop);
        centerLine.setFill(Color.TRANSPARENT);
        centerLine.setStroke(Color.rgb(255, 255, 255, 0.35));
        centerLine.setStrokeWidth(3);
        centerLine.getStrokeDashArray().addAll(26.0, 22.0);
        getChildren().add(centerLine);

        addCurb(track.BORDER, track.BORDER,
                track.WIDTH - 2 * track.BORDER, track.HEIGHT - 2 * track.BORDER);

        Rectangle island = new Rectangle(track.GRASS_X, track.GRASS_Y,
                track.GRASS_WIDTH, track.GRASS_HEIGHT);

        island.setFill(grassGradient());
        getChildren().add(island);

        addCurb(track.GRASS_X, track.GRASS_Y,
                track.GRASS_WIDTH, track.GRASS_HEIGHT);

        addStartLine();

        for (objectsintrack o : t.getObjects()) {
            Node node = createNode(o);
            objectNodes.put(o, node);
            getChildren().add(node);
        }

        if (SHOW_CHECKPOINTS) {
            for (checkpoint c : t.getCheckpoints()) {
                Rectangle r = new Rectangle(c.getX(), c.getY(), c.getWidth(), c.getHeight());
                r.setFill(Color.rgb(0, 212, 255, 0.18));
                r.setStroke(Color.web("#00d4ff"));
                r.setStrokeWidth(2);
                r.getStrokeDashArray().addAll(10.0, 8.0);

                Text number = new Text(String.valueOf(c.getCheckPointNumber()));
                number.setFont(Font.font("System", FontWeight.BOLD, 16));
                number.setFill(Color.WHITE);
                number.setX(c.getX() + c.getWidth() / 2 - number.getLayoutBounds().getWidth() / 2);
                number.setY(c.getY() + c.getHeight() / 2 + 6);

                getChildren().addAll(r, number);
            }
        }
    }

    public void update() {
        for (Map.Entry<objectsintrack, Node> entry : objectNodes.entrySet()) {
            entry.getValue().setVisible(entry.getKey().isActive());
        }
    }

    private LinearGradient grassGradient() {
        return new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#2f7d3a")),
                new Stop(1, Color.web("#1f5c2b")));
    }

    private void addCurb(double x, double y, double w, double h) {
        Rectangle red = new Rectangle(x, y, w, h);
        red.setFill(Color.TRANSPARENT);
        red.setStroke(Color.web("#e63946"));
        red.setStrokeWidth(7);

        Rectangle white = new Rectangle(x, y, w, h);
        white.setFill(Color.TRANSPARENT);
        white.setStroke(Color.WHITE);
        white.setStrokeWidth(7);
        white.getStrokeDashArray().addAll(18.0, 18.0);

        getChildren().addAll(red, white);
    }

    private void addStartLine() {
        double cell = track.START_WIDTH / 2;
        int rows = (int) (track.START_HEIGHT / (cell * 2));

        for (int row = 0; row < rows * 2; row++) {
            for (int col = 0; col < 2; col++) {
                Rectangle square = new Rectangle(track.START_X + col * cell,
                        track.START_Y + row * cell, cell, cell);

                square.setFill((row + col) % 2 == 0
                        ? Color.WHITE : Color.web("#12151c"));

                getChildren().add(square);
            }
        }
    }

    private Node createNode(objectsintrack o) {
        double x = o.getX();
        double y = o.getY();
        double w = o.getWidth();
        double h = o.getHeight();

        if (o instanceof oilspill) {
            Ellipse oil = new Ellipse(x + w / 2, y + h / 2, w / 2, h / 2);

            oil.setFill(new RadialGradient(0, 0, 0.4, 0.4, 0.8, true,
                    CycleMethod.NO_CYCLE,
                    new Stop(0, Color.rgb(90, 60, 160, 0.95)),
                    new Stop(1, Color.rgb(8, 8, 16, 0.97))));

            oil.setStroke(Color.rgb(140, 110, 220, 0.8));
            oil.setStrokeWidth(2);

            Ellipse shine = new Ellipse(x + w * 0.38, y + h * 0.36,
                    w * 0.14, h * 0.09);

            shine.setFill(Color.rgb(255, 255, 255, 0.35));

            return new Group(oil, shine);
        }

        if (o instanceof boost) {
            Rectangle pad = new Rectangle(x, y, w, h);

            pad.setFill(new LinearGradient(0, 0, 1, 0, true,
                    CycleMethod.NO_CYCLE,
                    new Stop(0, Color.web("#ffb703")),
                    new Stop(1, Color.web("#ffe066"))));

            pad.setStroke(Color.web("#fb8500"));
            pad.setStrokeWidth(3);
            pad.setArcWidth(10);
            pad.setArcHeight(10);
            pad.setEffect(new DropShadow(14, Color.web("#ffb703")));

            Text arrows = new Text(">>");
            arrows.setFont(Font.font("System", FontWeight.BOLD,
                    Math.max(12, Math.min(w, h) * 0.7)));

            arrows.setFill(Color.web("#7a3e00"));
            arrows.setX(x + w / 2 - arrows.getLayoutBounds().getWidth() / 2);
            arrows.setY(y + h / 2 + arrows.getLayoutBounds().getHeight() / 4);

            return new Group(pad, arrows);
        }

        if (o instanceof obstacle) {
            Rectangle box = new Rectangle(x, y, w, h);

            box.setFill(Color.web("#e63946"));
            box.setStroke(Color.WHITE);
            box.setStrokeWidth(2);
            box.setArcWidth(6);
            box.setArcHeight(6);
            box.setEffect(new DropShadow(8, Color.rgb(0, 0, 0, 0.7)));

            Line a = new Line(x + 3, y + 3, x + w - 3, y + h - 3);
            Line b = new Line(x + w - 3, y + 3, x + 3, y + h - 3);

            for (Line l : new Line[]{a, b}) {
                l.setStroke(Color.WHITE);
                l.setStrokeWidth(3);
            }

            return new Group(box, a, b);
        }

        Rectangle rect = new Rectangle(x, y, w, h);
        rect.setFill(Color.MAGENTA);

        return rect;
    }
}