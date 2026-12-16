package track;

import vechile.vehicle;
import java.util.HashSet;
import java.util.Set;

public abstract class objectsintrack {

    private double x;
    private double y;
    private double width;
    private double height;
    private boolean active;
    private final Set<vehicle> inside = new HashSet<>();

    public objectsintrack(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.active = true;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean touches(vehicle v) {
        return active
                && v.getX() >= x && v.getX() <= x + width
                && v.getY() >= y && v.getY() <= y + height;
    }

    public void check(vehicle v) {
        if (touches(v)) {
            if (inside.add(v)) {
                applyEffect(v);
            }
        } else {
            inside.remove(v);
        }
    }

    public abstract void applyEffect(vehicle v);
}