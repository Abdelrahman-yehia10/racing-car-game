package track;
import game.player;
public class obstacle extends objectsintrack {
    private double speedPenalty;
    private int damage;
    public obstacle(int id, double position, boolean active, double speedPenalty, int damage) {
        super(id, position, active);
        if (speedPenalty < 0) {
            throw new IllegalArgumentException("Speed penalty cannot be negative");
        }
        if (damage < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }
        this.speedPenalty = speedPenalty;
        this.damage = damage;
    }
    public double getSpeedPenalty() {
        return speedPenalty;
    }
    public int getDamage() {
        return damage;
    }
    @Override
    protected void onPlayerHit(player player) {
        player.addObstacle(speedPenalty, damage);
    }
}
