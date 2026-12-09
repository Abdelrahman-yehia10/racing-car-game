/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

/**
 *
 * @author hp
 */
public class Settings {

    private Race race;

    public Settings() {
        race = new Race();
    }

    public Race getRace() {
        return race;
    }

    public void setName(int playerNumber, String name) {
        if (playerNumber == 1) {
            race.getPlayer1().setName(name);
        } else if (playerNumber == 2) {
            race.getPlayer2().setName(name);
        }
    }

    public void setVehicle(int playerNumber, String vehicle) {
        if (playerNumber == 1) {
            race.getPlayer1().setVehicle(vehicle);
        } else if (playerNumber == 2) {
            race.getPlayer2().setVehicle(vehicle);
        }
    }

    public void setLapCount(int count) {
        race.getLap().setCount(count);
    }

    public boolean isReady() {
        return race.isReady();
    }

    public void reset() {
        race = new Race();
    }
}
