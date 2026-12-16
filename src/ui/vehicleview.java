package ui;

import javafx.scene.Group;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Paint;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import vechile.vehicle;
import java.util.ArrayList;
import java.util.List;

/** Draws the vehicle from above: a sports car, a truck with a trailer, or a motorbike with a rider. The front is on the right. */
public class vehicleview extends Group {

    private static final Color DARK = Color.web("#12151c");
    private static final Color GLASS = Color.web("#bfefff");

    private final List<Shape> mainParts = new ArrayList<>();   // parts whose outline shows boost / slipping

    public vehicleview(Color color, String vehicleName) {
        if ("Truck".equals(vehicleName)) {
            buildTruck(color);
        } else if ("Bike".equals(vehicleName)) {
            buildBike(color);
        } else {
            buildCar(color);
        }
    }

    public void update(vehicle v) {
        setTranslateX(v.getX());
        setTranslateY(v.getY());
        setRotate(Math.toDegrees(v.getHeading()));

        Color outline = DARK;
        if (v.isBoosted()) {
            outline = Color.GOLD;
        } else if (v.isSteeringLocked()) {
            outline = Color.CYAN;
        }
        for (Shape s : mainParts) {
            s.setStroke(outline);
        }
    }

    // ---------- sports car (60 x 28) ----------

    private void buildCar(Color color) {
        double w = 60, h = 28;
        for (double wx : new double[]{-w * 0.32, w * 0.2}) {
            add(rect(wx, -h / 2 - 2, 12, 6, 3, Color.web("#0b0d12")));
            add(rect(wx, h / 2 - 4, 12, 6, 3, Color.web("#0b0d12")));
        }

        add(main(rect(-w / 2, -h / 2, w, h, 18, shade(color))));
        add(rect(-w / 2 + 4, -5, w * 0.8, 3, 0, Color.rgb(255, 255, 255, 0.8)));      // two racing stripes
        add(rect(-w / 2 + 4, 2, w * 0.8, 3, 0, Color.rgb(255, 255, 255, 0.8)));

        add(poly(color.darker(), -w * 0.18, -h * 0.34, w * 0.1, -h * 0.34, w * 0.1, h * 0.34, -w * 0.18, h * 0.34));   // roof
        add(poly(GLASS, w * 0.1, -h * 0.34, w * 0.26, -h * 0.24, w * 0.26, h * 0.24, w * 0.1, h * 0.34));            // windshield
        add(poly(Color.web("#7fb6c9"), -w * 0.18, -h * 0.34, -w * 0.27, -h * 0.25, -w * 0.27, h * 0.25, -w * 0.18, h * 0.34)); // rear window

        add(rect(-w / 2 - 1, -h * 0.46, 5, h * 0.92, 2, DARK));                                   // spoiler
        add(rect(w / 2 - 5, -h / 2 + 2, 5, 4, 1, Color.web("#fff3a0")));                          // headlights
        add(rect(w / 2 - 5, h / 2 - 6, 5, 4, 1, Color.web("#fff3a0")));
    }

    // ---------- truck: cab + trailer (78 x 34) ----------

    private void buildTruck(Color color) {
        double w = 78, h = 34;
        for (double ax : new double[]{-w / 2 + 8, -w / 2 + 22, w / 2 - 14}) {
            add(rect(ax - 6, -h / 2 - 1, 12, 5, 2, Color.web("#0b0d12")));
            add(rect(ax - 6, h / 2 - 4, 12, 5, 2, Color.web("#0b0d12")));
        }

        // trailer: light box with ribs and a stripe in the player's color
        Rectangle trailer = rect(-w / 2, -h * 0.45, w - 28, h * 0.9, 4, shade(Color.web("#d7dbe2")));
        trailer.setStroke(DARK);
        trailer.setStrokeWidth(2);
        add(trailer);
        for (double x = -w / 2 + 8; x < w / 2 - 30; x += 10) {
            add(line(x, -h * 0.45 + 2, x, h * 0.45 - 2, Color.rgb(0, 0, 0, 0.18), 1.5));
        }
        add(rect(-w / 2 + 3, -4, w - 34, 8, 2, color));
        add(rect(w / 2 - 30, -5, 6, 10, 0, DARK));                                                // coupling

        // cab
        add(main(rect(w / 2 - 26, -h * 0.42, 26, h * 0.84, 8, shade(color))));
        add(rect(w / 2 - 24, -h * 0.34, 14, h * 0.68, 4, color.darker()));                       // roof
        add(rect(w / 2 - 9, -h * 0.3, 6, h * 0.6, 3, GLASS));                                    // windshield
        add(rect(w / 2 - 3, -h * 0.4, 3, 5, 1, Color.web("#fff3a0")));                           // headlights
        add(rect(w / 2 - 3, h * 0.4 - 5, 3, 5, 1, Color.web("#fff3a0")));
    }

    // ---------- bike: motorcycle with a rider (48 x 18) ----------

    private void buildBike(Color color) {
        double w = 48, h = 18;
        add(rect(-w / 2, -2.5, 13, 5, 2.5, Color.web("#0b0d12")));                               // rear wheel
        add(rect(w / 2 - 13, -2.5, 13, 5, 2.5, Color.web("#0b0d12")));                           // front wheel
        add(rect(-15, -3.5, 12, 7, 3, DARK));                                                    // seat

        Ellipse tank = new Ellipse(7, 0, 9, 5.5);
        add(main(tank, shade(color)));

        add(rect(w / 2 - 14, -h / 2, 3, h, 1.5, DARK));                                          // handlebar
        add(line(0, -5, w / 2 - 13, -8, Color.web("#2b2f3a"), 3));                               // arms
        add(line(0, 5, w / 2 - 13, 8, Color.web("#2b2f3a"), 3));

        Ellipse body = new Ellipse(-2, 0, 7, 7.5);                                               // rider's back
        add(main(body, shade(color.darker())));
        Circle helmet = new Circle(0, 0, 4.8, Color.WHITE);
        helmet.setStroke(DARK);
        helmet.setStrokeWidth(1.5);
        add(helmet);

        add(rect(w / 2 - 3, -2, 3, 4, 1, Color.web("#fff3a0")));                                 // headlight
    }

    // ---------- small helpers ----------

    private void add(javafx.scene.Node n) {
        getChildren().add(n);
    }

    private Rectangle rect(double x, double y, double w, double h, double arc, Paint fill) {
        Rectangle r = new Rectangle(x, y, w, h);
        r.setArcWidth(arc);
        r.setArcHeight(arc);
        r.setFill(fill);
        return r;
    }

    private Polygon poly(Paint fill, double... points) {
        Polygon p = new Polygon(points);
        p.setFill(fill);
        return p;
    }

    private Line line(double x1, double y1, double x2, double y2, Paint stroke, double width) {
        Line l = new Line(x1, y1, x2, y2);
        l.setStroke(stroke);
        l.setStrokeWidth(width);
        return l;
    }

    private Shape main(Shape s) {
        s.setStroke(DARK);
        s.setStrokeWidth(2.5);
        s.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.7)));
        mainParts.add(s);
        return s;
    }

    private Shape main(Shape s, Paint fill) {
        s.setFill(fill);
        return main(s);
    }

    private static LinearGradient shade(Color c) {
        return new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, c.brighter()), new Stop(1, c.darker()));
    }
}