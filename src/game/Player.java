package game;

import vechile.vehicle;


public class Player {

    private String name;
    private String vehicleName;      
    private vehicle car;              

    private int lapsCompleted;
    private int currentCheckpoint;    
    private double finishTime;        

    public Player(String name) {
        this.name = name;
        this.vehicleName = "";
        this.lapsCompleted = 0;
        this.currentCheckpoint = 0;
        this.finishTime = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.equals("")) {
            this.name = name;
        }
    }

    public String getVehicle() {
        return vehicleName;
    }

    public void setVehicle(String vehicle) {
        this.vehicleName = vehicle;
    }

    public boolean isReady() {
        if (vehicleName.equals("")) {
            return false;
        }
        return true;
    }

    public vehicle getCar() {
        return car;
    }

    public void setCar(vehicle car) {
        this.car = car;
    }

    public int getLapsCompleted() {
        return lapsCompleted;
    }

    public int getCurrentCheckpoint() {
        return currentCheckpoint;
    }

    public void advanceCheckpoint() {
        currentCheckpoint++;
    }

    public void completeLap() {
        lapsCompleted++;
        currentCheckpoint = 0;
    }

    public double getFinishTime() {
        return finishTime;
    }

    public void setFinishTime(double finishTime) {
        this.finishTime = finishTime;
    }

    public void resetProgress() {
        lapsCompleted = 0;
        currentCheckpoint = 0;
        finishTime = 0;
    }
}