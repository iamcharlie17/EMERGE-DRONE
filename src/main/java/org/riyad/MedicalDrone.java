package org.riyad;

public class MedicalDrone extends Drone {
    @Override
    public String getDescription() {
        return "Medical Assistance Drone";
    }

    @Override
    public int getPowerUsage() {
        return 40;
    }
}
