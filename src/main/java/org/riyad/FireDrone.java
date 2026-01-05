package org.riyad;

public class FireDrone extends Drone {

    @Override
    public String getDescription() {
        return "Fire Response Drone";
    }

    @Override
    public int getPowerUsage() {
        return 50;
    }
}
