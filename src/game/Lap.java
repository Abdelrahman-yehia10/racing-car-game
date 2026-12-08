package game;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hp
 */
public class Lap {

    private int count;

    public Lap() {
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        if (count == 1 || count == 3 || count == 5) {
            this.count = count;
        }
    }

    public boolean isReady() {
        if (count == 0) {
            return false;
        }
        return true;
    }
}
