package track;
import game.player;
import java.util.HashSet;
import java.util.Set;
public abstract class objectsintrack {
    private int id;
    private double position;
    private boolean active;
    private Set<player> playersTouching = new HashSet<>();

    public objectsintrack(int id, double position, boolean active) {
        if (position < 0) {
            throw new IllegalArgumentException("Position cannot be negative");
        }
        this.id = id;
        this.position = position;
        this.active = active;
    }
    public int getId() {
        return id;
    }
    public double getPosition() {
        return position;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean activation) {
        active = activation;
    }
    public boolean collidesWith(player player) {
        if (player == null || !active) {
            return false;
        }
        return Math.abs(player.getPosition() - position) <= 1.0;
    }
    // call every update: returns true only on the update the player first touches this object
    public final boolean checkCollision(player player) {
        if (player == null) {
            return false;
        }
        if (!collidesWith(player)) {
            playersTouching.remove(player);
            return false;
        }
        if (playersTouching.add(player)) {
            onPlayerHit(player);
            return true;
        }
        return false;
    }
    protected abstract void onPlayerHit(player player);

    public void reset() {
        playersTouching.clear();
    }
}
