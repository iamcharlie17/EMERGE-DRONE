package org.riyad;

public class MedicalKitDecorator extends DroneDecorator {

    public MedicalKitDecorator(Drone drone) {
        super(drone);
    }

    @Override
    public String getDescription() {
        return drone.getDescription() + " + Medical Kit";
    }

    @Override
    public int getPowerUsage() {
        return drone.getPowerUsage() + 15;
    }
}
