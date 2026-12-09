
package vechile;


public class bike extends vehicle {

    public bike() {

        super("Bike", 150, 7, 9);
    }


    @Override
    public void onCollision() {

        reduceSpeed(50);
    }

}

