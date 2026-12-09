package track;
import game.player;
public class boost extends objectsintrack {
    private double boostAmount;
    private int duration;
    private boolean available;
    public boost(int id, double position, boolean active, double boostAmount, int duration) {
        super(id, position, active);
        if (boostAmount <= 0) {
            throw new IllegalArgumentException("Boost amount must be greater than 0");
        }
        if (duration <= 0) {
            throw new IllegalArgumentException("Boost duration must be greater than 0");
        }
        this.boostAmount = boostAmount;
        this.duration = duration;
        this.available = true;
    }
    public double getBoostAmount() {
        return boostAmount;
    }
    public int getDuration() {
        return duration;
    }
    public boolean isAvailable() {
        return available;
    }
    @Override
    protected void onPlayerHit(player player) {
        if (!available) {
            return;
        }
        player.applyBoost(boostAmount, duration);
        available = false;
    }
    @Override
    public void reset() {
        super.reset();
        available = true;
    }
}
