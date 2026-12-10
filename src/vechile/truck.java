package vechile;


public class truck extends vehicle {

    public truck() {

        super("Truck", 200, 100, 60);
    }


    @Override
    public void onCollision() {

        reduceSpeed(10);
    }

}