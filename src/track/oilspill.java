package track;

import vechile.vehicle;

public class oilspill extends objectsintrack {

    private double slipDuration;

    public oilspill(double x, double y, double width, double height,
                    double slipDuration) {
        super(x, y, width, height);
        this.slipDuration = slipDuration;
    }

    public double getSlipDuration() {
        return slipDuration;
    }

    @Override
    public void check(vehicle v) {
        if (touches(v)) {
            applyEffect(v);
        }
    }

    @Override
    public void applyEffect(vehicle v) {
        v.loseSteeringControl(slipDuration);
    }
}