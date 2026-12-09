package track;
import game.player;
import java.util.HashSet;
import java.util.Set;
public class checkpoint extends objectsintrack {
    private int checkPointNumber;
    private Set<player> passedBy = new HashSet<>();

    public checkpoint(int id, double position, boolean active, int checkPointNumber) {
        super(id, position, active);
        if (checkPointNumber < 0) {
            throw new IllegalArgumentException("Checkpoint number cannot be negative");
        }
        this.checkPointNumber = checkPointNumber;
    }
    public int getCheckPointNumber() {
        return checkPointNumber;
    }
    public boolean isPassedBy(player player) {
        return passedBy.contains(player);
    }
    public void markPassed(player player) {
        if (player != null) {
            passedBy.add(player);
        }
    }
    @Override
    protected void onPlayerHit(player player) {
        markPassed(player);
    }
    public void resetFor(player player) {
        passedBy.remove(player);
    }
    @Override
    public void reset() {
        super.reset();
        passedBy.clear();
    }
}
