package ui;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import vechile.vehicle;

public class vehicleview extends Group {

    private final Rectangle body = new Rectangle();
    private final Rectangle windshield = new Rectangle();

    public vehicleview(Color color, String vehicleName) {
        double w = 60;
        double h = 28;
        if ("Truck".equals(vehicleName)) {
            w = 78;
            h = 34;
        } else if ("Bike".equals(vehicleName)) {
            w = 48;
            h = 18;
        }

        body.setX(-w / 2);
        body.setY(-h / 2);
        body.setWidth(w);
        body.setHeight(h);
        body.setArcWidth(8);
        body.setArcHeight(8);
        body.setFill(color);
        body.setStroke(Color.BLACK);
        body.setStrokeWidth(2);

        windshield.setX(w * 0.1);
        windshield.setY(-h * 0.35);
        windshield.setWidth(w * 0.25);
        windshield.setHeight(h * 0.7);
        windshield.setFill(Color.LIGHTCYAN);
        windshield.setStroke(Color.BLACK);

        getChildren().addAll(body, windshield);
    }

    public void update(vehicle v) {
        setTranslateX(v.getX());
        setTranslateY(v.getY());
        setRotate(Math.toDegrees(v.getHeading()));

        if (v.isBoosted()) {
            body.setStroke(Color.GOLD);
        } else if (v.isSteeringLocked()) {
            body.setStroke(Color.CYAN);
        } else {
            body.setStroke(Color.BLACK);
        }
    }
}