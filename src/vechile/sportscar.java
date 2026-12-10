
package vechile;


public class sportscar extends vehicle {

    public sportscar() {

        super("Sports Car", 300, 200, 100);
    }


    @Override
    public void onCollision() {

        reduceSpeed(40);

    }

}