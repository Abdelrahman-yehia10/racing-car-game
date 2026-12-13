package track;

import vechile.vehicle;

public class obstacle extends objectsintrack {

    public obstacle(double x, double y, double width, double height) {
        super(x, y, width, height);
    }

    @Override
    public void applyEffect(vehicle v) {
        v.onCollision();
        setActive(false);
    }
}
