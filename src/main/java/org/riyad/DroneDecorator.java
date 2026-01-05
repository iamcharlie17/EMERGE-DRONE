package org.riyad;

public abstract class DroneDecorator extends Drone {
    protected Drone drone;

    public DroneDecorator(Drone drone) {
        this.drone = drone;
    }

    @Override
    public void setNavigationStrategy(NavigationStrategy strategy) {
        drone.setNavigationStrategy(strategy);
    }

    @Override
    public void navigate() {
        drone.navigate();
    }
}
