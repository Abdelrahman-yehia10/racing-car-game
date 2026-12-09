
package vechile;


public class truck extends vehicle {

    public truck() {

        super("Truck", 100, 4, 3);
    }


    @Override
    public void onCollision() {

        reduceSpeed(10);
    }

}
