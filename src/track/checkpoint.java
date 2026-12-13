package track;

import vechile.vehicle;

public class checkpoint extends objectsintrack {

    private int checkPointNumber;

    public checkpoint(double x, double y, double width, double height, int checkPointNumber) {
        super(x, y, width, height);
        this.checkPointNumber = checkPointNumber;
    }

    public int getCheckPointNumber() {
        return checkPointNumber;
    }

    @Override
    public void applyEffect(vehicle v) {
    }
}
