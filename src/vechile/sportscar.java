/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vechile;

/**
 *
 * @author Hello
 */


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

