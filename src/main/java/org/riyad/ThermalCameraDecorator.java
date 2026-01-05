package org.riyad;

public class ThermalCameraDecorator extends DroneDecorator {

    public ThermalCameraDecorator(Drone drone) {
        super(drone);
    }

    @Override
    public String getDescription() {
        return drone.getDescription() + " + Thermal Camera";
    }

    @Override
    public int getPowerUsage() {
        return drone.getPowerUsage() + 20;
    }
}
