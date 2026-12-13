package track;

import vechile.vehicle;

public class boost extends objectsintrack {

    private double boostAmount;
    private double duration;

    public boost(double x, double y, double width, double height, double boostAmount, double duration) {
        super(x, y, width, height);
        this.boostAmount = boostAmount;
        this.duration = duration;
    }
    public double getBoostAmount() {
        return boostAmount;
    }

    public double getDuration() {
        return duration;
    }

    @Override
    public void applyEffect(vehicle v) {
        v.applyBoost(boostAmount, duration);
        setActive(false);
    }
}
