package game;

import track.track;
import vechile.bike;
import vechile.sportscar;
import vechile.truck;
import vechile.vehicle;


public class Race {

    public static final String SPORTS_CAR = "Sports Car";
    public static final String TRUCK = "Truck";
    public static final String BIKE = "Bike";

    private static final double COAST_FACTOR = 0.25;

    private Player player1;
    private Player player2;
    private Lap lap;

    private track raceTrack;
    private double elapsedTime;
    private boolean started;
    private boolean finished;
    private Player winner;

    private final boolean[][] controls = new boolean[2][4];

    public Race() {
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");
        lap = new Lap();
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public Lap getLap() {
        return lap;
    }

    public boolean isReady() {
        if (player1.isReady() && player2.isReady() && lap.isReady()) {
            return true;
        }
        return false;
    }

    public void prepare() {
        if (!isReady()) {
            throw new IllegalStateException("Both players must choose a vehicle and the laps first");
        }
        raceTrack = new track();
        player1.setCar(createVehicle(player1.getVehicle()));
        player2.setCar(createVehicle(player2.getVehicle()));
        reset();
    }

    public void reset() {
        if (raceTrack == null) {
            prepare();
            return;
        }
        raceTrack.reset();
        player1.getCar().reset();
        player2.getCar().reset();
        raceTrack.placeAtStart(player1.getCar(), 1);
        raceTrack.placeAtStart(player2.getCar(), 2);
        player1.resetProgress();
        player2.resetProgress();

        elapsedTime = 0;
        started = false;
        finished = false;
        winner = null;
        for (boolean[] c : controls) {
            java.util.Arrays.fill(c, false);
        }
    }

    public static vehicle createVehicle(String name) {
        if (SPORTS_CAR.equals(name)) {
            return new sportscar();
        }
        if (TRUCK.equals(name)) {
            return new truck();
        }
        if (BIKE.equals(name)) {
            return new bike();
        }
        throw new IllegalArgumentException("Unknown vehicle: " + name);
    }

        public void start() {
        started = true;
    }

    public void setControls(int playerNumber, boolean accelerate, boolean brake, boolean left, boolean right) {
        boolean[] c = controls[playerNumber - 1];
        c[0] = accelerate;
        c[1] = brake;
        c[2] = left;
        c[3] = right;
    }
    public void update(double dt) {
        if (!started || finished) {
            return;
        }
        elapsedTime += dt;
        updatePlayer(player1, 0, dt);
        updatePlayer(player2, 1, dt);
    }

    private void updatePlayer(Player p, int index, double dt) {
        vehicle v = p.getCar();
        boolean[] c = controls[index];

        if (c[0]) {
            v.accelerate(dt);
        }
        if (c[1]) {
            v.brake(dt);
        }
        if (!c[0] && !c[1]) {
            v.brake(dt * COAST_FACTOR);          
        }
        if (c[2]) {
            v.steer(-1, dt);
        }
        if (c[3]) {
            v.steer(1, dt);
        }

        v.update(dt);
        raceTrack.update(v, dt);             

        if (raceTrack.passedCheckpoint(v, p.getCurrentCheckpoint())) {
            p.advanceCheckpoint();
        }
        if (raceTrack.finishedLap(v, p.getCurrentCheckpoint())) {
            p.completeLap();
            if (p.getLapsCompleted() >= lap.getCount() && winner == null) {
                p.setFinishTime(elapsedTime);
                winner = p;
                finished = true;
            }
        }
    }

    public track getTrack() {
        return raceTrack;
    }

    public int getTotalLaps() {
        return lap.getCount();
    }

    public double getElapsedTime() {
        return elapsedTime;
    }

    public boolean isStarted() {
        return started;
    }

    public boolean isFinished() {
        return finished;
    }
    public Player getWinner() {
        return winner;
    }
}