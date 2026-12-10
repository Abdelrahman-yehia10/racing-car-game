package vechile;


public class bike extends vehicle {

    public bike() {

        super("Bike", 250, 150, 130);
    }


    @Override
    public void onCollision() {

        reduceSpeed(50);
    }

}