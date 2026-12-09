package track;
import game.player;
public class oilspill extends objectsintrack {
    private int slipDurationSeconds;
    private double slipStrength;
    public oilspill(int id, double position, boolean active, int slipDurationSeconds, double slipStrength) {
        super(id, position, active);
        if (slipDurationSeconds <= 0) {
            throw new IllegalArgumentException("Slip duration must be greater than 0");
        }
        if (slipStrength <= 0) {
            throw new IllegalArgumentException("Slip strength must be greater than 0");
        }
        this.slipDurationSeconds = slipDurationSeconds;
        this.slipStrength = slipStrength;
    }
    public int getSlipDurationSeconds() {
        return slipDurationSeconds;
    }
    public double getSlipStrength() {
        return slipStrength;
    }
    @Override
    protected void onPlayerHit(player player) {
        player.startSlip(slipStrength, slipDurationSeconds);
    }
    public void resetPlayerSlip(player player) {
        if (player != null) {
            player.stopSlip();
        }
    }
}
