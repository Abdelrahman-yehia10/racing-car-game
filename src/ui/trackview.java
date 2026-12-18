package ui;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Paint;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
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

/** Formula 1 style circuit in the black and white theme: asphalt with a racing line, gravel traps, tyre wall, start lights. */
public class trackview extends Pane {

    private static final boolean SHOW_CHECKPOINTS = false;

    private final Map<objectsintrack, Node> objectNodes = new LinkedHashMap<>();

    public trackview(track t) {
        double w = track.WIDTH, h = track.HEIGHT, b = track.BORDER;
        double gx = track.GRASS_X, gy = track.GRASS_Y, gw = track.GRASS_WIDTH, gh = track.GRASS_HEIGHT;

        setMinSize(w, h);
        setPrefSize(w, h);
        setMaxSize(w, h);

        // night background (the same dark gradient as the menus)
        getChildren().add(new Rectangle(w, h, gradient(false, "#12151c", "#262c3a")));

        // asphalt road with a soft shadow
        Rectangle road = new Rectangle(b, b, w - 2 * b, h - 2 * b);
        road.setFill(gradient(false, "#4a4f5a", "#2e323b"));
        road.setEffect(new DropShadow(20, Color.rgb(0, 0, 0, 0.7)));
        getChildren().add(road);
        for (double x = b + 20; x < w - b; x += 45) {                 // faint texture lines
            Line line = new Line(x, b + 10, x + 15, h - b - 10);
            line.setStroke(Color.rgb(255, 255, 255, 0.03));
            line.setStrokeWidth(2);
            getChildren().add(line);
        }

        // highway markings: solid white edge lines and dashed lines between three lanes
        double ox2 = w - b, oy2 = h - b;                          // outer edge of the road
        double ix1 = gx, iy1 = gy, ix2 = gx + gw, iy2 = gy + gh;  // inner edge (the island)
        for (double f : new double[]{0.07, 0.93}) {
            getChildren().add(laneLine(b, oy2, ox2, ix1, iy1, ix2, iy2, f, false));
        }
        for (double f : new double[]{1.0 / 3, 2.0 / 3}) {
            getChildren().add(laneLine(b, oy2, ox2, ix1, iy1, ix2, iy2, f, true));
        }

        addCurb(b, b, w - 2 * b, h - 2 * b, 0);

        // the middle island: gravel trap along the curb, dark infield in the middle
        Rectangle island = rounded(new Rectangle(gx, gy, gw, gh), gh);       // oval island (full round ends)
        island.setFill(gradient(true, "#171a22", "#272d3b"));
        getChildren().add(island);

        Rectangle gravel = outline(rounded(new Rectangle(gx + 24, gy + 24, gw - 48, gh - 48), gh - 48),
                Color.rgb(150, 154, 162, 0.55), 42);
        Rectangle speckle = outline(rounded(new Rectangle(gx + 24, gy + 24, gw - 48, gh - 48), gh - 48),
                Color.rgb(255, 255, 255, 0.35), 38);
        speckle.getStrokeDashArray().addAll(2.0, 6.0);
        Group gravelTrap = new Group(gravel, speckle);
        gravelTrap.setClip(rounded(new Rectangle(gx, gy, gw, gh), gh));
        getChildren().add(gravelTrap);

        addCurb(gx, gy, gw, gh, gh);

        addTyreWall(w, h);
        addStartLine();
        addStartLights();

        for (objectsintrack o : t.getObjects()) {
            Node node = createNode(o);
            objectNodes.put(o, node);
            getChildren().add(node);
        }

        Rectangle vignette = new Rectangle(w, h);
        vignette.setFill(new RadialGradient(0, 0, 0.5, 0.5, 0.75, true, CycleMethod.NO_CYCLE,
                new Stop(0.6, Color.TRANSPARENT), new Stop(1, Color.rgb(0, 0, 0, 0.35))));
        vignette.setMouseTransparent(true);
        getChildren().add(vignette);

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
        for (Map.Entry<objectsintrack, Node> e : objectNodes.entrySet()) {
            e.getValue().setVisible(e.getKey().isActive());
        }
    }

    // ---------- drawing parts ----------

    /** Black and white curb: a solid black band with white dashes on top. */
    private void addCurb(double x, double y, double w, double h, double arc) {
        Rectangle black = outline(rounded(new Rectangle(x, y, w, h), arc), Color.web("#0a0b0e"), 9);
        Rectangle white = outline(rounded(new Rectangle(x, y, w, h), arc), Color.WHITE, 9);
        white.getStrokeDashArray().addAll(18.0, 18.0);
        getChildren().addAll(black, white);
    }

    /**
     * A line that runs around the whole road, a fraction f of the way from the outer edge
     * (f = 0) to the island (f = 1). Dashed = lane divider, solid = edge line.
     */
    private Rectangle laneLine(double b, double oy2, double ox2, double ix1, double iy1,
                               double ix2, double iy2, double f, boolean dashed) {
        double x1 = b + f * (ix1 - b);
        double y1 = b + f * (iy1 - b);
        double x2 = ox2 - f * (ox2 - ix2);
        double y2 = oy2 - f * (oy2 - iy2);
        Rectangle line = outline(rounded(new Rectangle(x1, y1, x2 - x1, y2 - y1), f * (iy2 - iy1)),
                Color.rgb(255, 255, 255, dashed ? 0.7 : 0.9), 3);
        if (dashed) {
            line.getStrokeDashArray().addAll(30.0, 26.0);
        }
        return line;
    }

    /** Tyre barrier along the outer edge of the screen: black tyres with white and gray bands. */
    private void addTyreWall(double w, double h) {
        for (double x = 10; x < w; x += 20) {
            addTyre(x, 10);
            addTyre(x, h - 10);
        }
        for (double y = 30; y < h - 10; y += 20) {
            addTyre(10, y);
            addTyre(w - 10, y);
        }
    }

    private void addTyre(double x, double y) {
        boolean white = ((int) (x + y) / 20) % 2 == 0;
        getChildren().addAll(new Circle(x, y, 9, Color.web("#0a0b0e")),
                new Circle(x, y, 5, white ? Color.WHITE : Color.web("#555a66")),
                new Circle(x, y, 2.5, Color.web("#0a0b0e")));
    }

    /** Start gantry with five red lights next to the start line. */
    private void addStartLights() {
        double x = track.START_X + track.START_WIDTH + 8;
        Rectangle bar = new Rectangle(x, track.START_Y, 12, track.START_HEIGHT);
        bar.setFill(Color.web("#0a0b0e"));
        bar.setStroke(Color.WHITE);
        bar.setStrokeWidth(2);
        bar.setArcWidth(6);
        bar.setArcHeight(6);
        getChildren().add(bar);
        for (int i = 0; i < 5; i++) {
            Circle light = new Circle(x + 6, track.START_Y + 20 + i * (track.START_HEIGHT - 40) / 4, 4.5,
                    Color.web("#e63946"));
            light.setEffect(new DropShadow(8, Color.web("#e63946")));
            getChildren().add(light);
        }
    }

    private void addStartLine() {
        double cell = track.START_WIDTH / 2;
        int rows = (int) (track.START_HEIGHT / cell);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < 2; col++) {
                Rectangle square = new Rectangle(track.START_X + col * cell,
                        track.START_Y + row * cell, cell, cell);
                square.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.web("#0a0b0e"));
                getChildren().add(square);
            }
        }
    }

    private Node createNode(objectsintrack o) {
        double x = o.getX(), y = o.getY(), w = o.getWidth(), h = o.getHeight();

        if (o instanceof oilspill) {
            Ellipse oil = new Ellipse(x + w / 2, y + h / 2, w / 2, h / 2);
            oil.setFill(new RadialGradient(0, 0, 0.4, 0.4, 0.8, true, CycleMethod.NO_CYCLE,
                    new Stop(0, Color.web("#4a4360")), new Stop(0.5, Color.web("#17151f")),
                    new Stop(1, Color.web("#050507"))));
            oil.setStroke(Color.web("#8f88aa"));
            oil.setStrokeWidth(2);
            Ellipse shine = new Ellipse(x + w * 0.38, y + h * 0.36, w * 0.14, h * 0.09);
            shine.setFill(Color.rgb(255, 255, 255, 0.4));
            return new Group(oil, shine);
        }

        Rectangle pad = new Rectangle(x, y, w, h);
        pad.setStrokeWidth(2);

        if (o instanceof boost) {
            pad.setFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                    new Stop(0, Color.web("#0077ff")), new Stop(0.5, Color.web("#00d4ff")),
                    new Stop(1, Color.web("#0077ff"))));
            pad.setStroke(Color.web("#80eaff"));
            pad.setArcWidth(12);
            pad.setArcHeight(12);
            pad.setEffect(new DropShadow(16, Color.web("#00bfff")));
            Text arrows = new Text(">>");
            arrows.setFont(Font.font("System", FontWeight.BOLD, Math.max(12, Math.min(w, h) * 0.7)));
            arrows.setFill(Color.WHITE);
            arrows.setX(x + w / 2 - arrows.getLayoutBounds().getWidth() / 2);
            arrows.setY(y + h / 2 + arrows.getLayoutBounds().getHeight() / 4);
            return new Group(pad, arrows);
        }

        if (o instanceof obstacle) {                                   // red crate with a white X
            pad.setFill(Color.web("#e63946"));
            pad.setStroke(Color.WHITE);
            pad.setArcWidth(6);
            pad.setArcHeight(6);
            pad.setEffect(new DropShadow(8, Color.rgb(0, 0, 0, 0.7)));
            Group crate = new Group(pad);
            crate.getChildren().addAll(cross(x + 3, y + 3, x + w - 3, y + h - 3),
                    cross(x + w - 3, y + 3, x + 3, y + h - 3));
            return crate;
        }

        pad.setFill(Color.GRAY);
        return pad;
    }

    // ---------- helpers ----------

    private static LinearGradient gradient(boolean diagonal, String from, String to) {
        return new LinearGradient(0, 0, diagonal ? 1 : 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web(from)), new Stop(1, Color.web(to)));
    }

    /** Rounds the corners of a rectangle (arc = diameter of the corner circle). */
    private static Rectangle rounded(Rectangle r, double arc) {
        r.setArcWidth(arc);
        r.setArcHeight(arc);
        return r;
    }

    private static Rectangle outline(Rectangle r, Paint stroke, double width) {
        r.setFill(Color.TRANSPARENT);
        r.setStroke(stroke);
        r.setStrokeWidth(width);
        return r;
    }

    private static Line cross(double x1, double y1, double x2, double y2) {
        Line l = new Line(x1, y1, x2, y2);
        l.setStroke(Color.WHITE);
        l.setStrokeWidth(3);
        return l;
    }
}