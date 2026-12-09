
package vechile;


public class sportscar extends vehicle {

    public sportscar() {

        super("Sports Car", 200, 10, 6);
    }


    @Override
    public void onCollision() {

        reduceSpeed(40);

        loseSteeringControl(0.5);
    }

}

