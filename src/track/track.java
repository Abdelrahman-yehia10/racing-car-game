package track;

import java.util.ArrayList;
import vechile.vehicle;

public class track {

    public static final double WIDTH = 1000;
    public static final double HEIGHT = 700;
    public static final double BORDER = 20;
    public static final double GRASS_X = 220;
    public static final double GRASS_Y = 220;
    public static final double GRASS_WIDTH = 560;
    public static final double GRASS_HEIGHT = 260;
    public static final double START_X = 400;
    public static final double START_Y = 20;
    public static final double START_WIDTH = 10;
    public static final double START_HEIGHT = 200;
    private static final double GRASS_SPEED = 20;

    private ArrayList<objectsintrack> objects;
    private ArrayList<checkpoint> checkpoints;

    public track() {
        objects = new ArrayList<>();
        objects.add(new obstacle(620, 60, 30, 30));
        objects.add(new obstacle(860, 380, 30, 30));
        objects.add(new obstacle(90, 420, 30, 30));
        objects.add(new boost(540, 150, 40, 30, 60, 2));
        objects.add(new boost(480, 520, 40, 30, 60, 2));
        objects.add(new oilspill(560, 600, 50, 40, 1));
        objects.add(new oilspill(130, 250, 50, 40, 1));

        checkpoints = new ArrayList<>();
        checkpoints.add(new checkpoint(780, 250, 220, 20, 1));
        checkpoints.add(new checkpoint(680, 480, 20, 220, 2));
        checkpoints.add(new checkpoint(300, 480, 20, 220, 3));
        checkpoints.add(new checkpoint(0, 340, 220, 20, 4));
    }

    public ArrayList<objectsintrack> getObjects() {
        return objects;
    }

    public ArrayList<checkpoint> getCheckpoints() {
        return checkpoints;
    }

    public void placeAtStart(vehicle v, int playerNumber) {
        v.setPosition(START_X - 30, START_Y + playerNumber * 65);
        v.setHeading(0);
    }

    public void update(vehicle v, double deltaTime) {
        for (objectsintrack object : objects) {
            object.check(v);
        }

        if (isOnGrass(v) && v.getSpeed() > GRASS_SPEED) {
            v.brake(deltaTime * 10);
        }

        keepInsideScreen(v);
    }

    public boolean isOnGrass(vehicle v) {
        double x = v.getX();
        double y = v.getY();

        boolean outside = x < BORDER || x > WIDTH - BORDER
                || y < BORDER || y > HEIGHT - BORDER;

        // the middle island is an oval (a rectangle with fully rounded ends)
        double radius = GRASS_HEIGHT / 2;
        double centerY = GRASS_Y + radius;
        double nearestX = Math.max(GRASS_X + radius, Math.min(x, GRASS_X + GRASS_WIDTH - radius));
        double dx = x - nearestX;
        double dy = y - centerY;
        boolean middle = x > GRASS_X && x < GRASS_X + GRASS_WIDTH
                && dx * dx + dy * dy < radius * radius;

        return outside || middle;
    }

    private void keepInsideScreen(vehicle v) {
        double x = v.getX();
        double y = v.getY();

        if (x < 0) {
            x = 0;
        }
        if (x > WIDTH) {
            x = WIDTH;
        }
        if (y < 0) {
            y = 0;
        }
        if (y > HEIGHT) {
            y = HEIGHT;
        }

        v.setPosition(x, y);
    }

    public boolean passedCheckpoint(vehicle v, int index) {
        return index < checkpoints.size() && checkpoints.get(index).touches(v);
    }

    public boolean finishedLap(vehicle v, int index) {
        return index == checkpoints.size()
                && v.getX() >= START_X && v.getX() <= START_X + START_WIDTH
                && v.getY() >= 0 && v.getY() <= START_Y + START_HEIGHT;
    }

    public void reset() {
        for (objectsintrack object : objects) {
            object.setActive(true);
        }
    }
}