package org.riyad;

public class DroneFactory {

    public static Drone createDrone(String type) {
        if (type.equalsIgnoreCase("fire")) {
            return new FireDrone();
        }
        throw new IllegalArgumentException("Unknown drone type");
    }
}
