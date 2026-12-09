package track;
import game.player;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class track {
    private String name;
    private double length;
    private List<objectsintrack> objects;
    public track(String name, double length) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Track name cannot be empty");
        }
        if (length <= 0) {
            throw new IllegalArgumentException("Track length must be greater than 0");
        }
        this.name = name;
        this.length = length;
        this.objects = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public double getLength() {
        return length;
    }
    public void addObject(objectsintrack object) {
        if (object == null) {
            return;
        }
        if (object.getPosition() > length) {
            throw new IllegalArgumentException("Object position is outside the track");
        }
        for (objectsintrack existing : objects) {
            if (existing.getId() == object.getId()) {
                throw new IllegalArgumentException("An object with id " + object.getId() + " already exists");
            }
        }
        objects.add(object);
    }
    public List<objectsintrack> getObjects() {
        return Collections.unmodifiableList(objects);
    }
    public void checkCollisions(player player) {
        if (player == null) {
            return;
        }
        int next = nextCheckpointNumber(player);
        for (objectsintrack object : objects) {
            if (object instanceof checkpoint
                    && ((checkpoint) object).getCheckPointNumber() != next) {
                continue; // wrong order: ignore this checkpoint for now
            }
            object.checkCollision(player);
        }
    }
    public int nextCheckpointNumber(player player) {
        int next = -1;
        for (objectsintrack object : objects) {
            if (object instanceof checkpoint) {
                checkpoint cp = (checkpoint) object;
                if (!cp.isPassedBy(player) && (next == -1 || cp.getCheckPointNumber() < next)) {
                    next = cp.getCheckPointNumber();
                }
            }
        }
        return next;
    }
    public boolean allCheckpointsPassed(player player) {
        return nextCheckpointNumber(player) == -1;
    }
    public void resetCheckpointsFor(player player) {
        for (objectsintrack object : objects) {
            if (object instanceof checkpoint) {
                ((checkpoint) object).resetFor(player);
            }
        }
    }
    public void reset() {
        for (objectsintrack object : objects) {
            object.reset();
        }
    }
}
