/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vechile;
;

public class truck extends vehicle {

    public truck() {

        super("Truck", 100, 4, 3);
    }


    @Override
    public void onCollision() {

        reduceSpeed(10);
    }

}
