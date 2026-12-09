/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package game;

/**
 *
 * @author hp
 */
public class Race {

    private Player player1;
    private Player player2;
    private Lap lap;

    public Race() {
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");
        lap = new Lap();
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public Lap getLap() {
        return lap;
    }

    public boolean isReady() {
        if (player1.isReady() && player2.isReady() && lap.isReady()) {
            return true;
        }
        return false;
    }
}
