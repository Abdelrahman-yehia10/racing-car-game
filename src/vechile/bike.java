/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

