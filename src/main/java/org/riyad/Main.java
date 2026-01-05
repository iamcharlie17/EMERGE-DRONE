package org.riyad;

public class Main {
    public static void main(String[] args) {

        /* ================= FIRE EMERGENCY ================= */

        // FACTORY
        Drone fireDrone = DroneFactory.createDrone("fire");

        // DECORATOR
        fireDrone = new ThermalCameraDecorator(fireDrone);

        // STRATEGY
        fireDrone.setNavigationStrategy(new ObstacleAvoidanceNavigation());

        System.out.println("Drone Description: " + fireDrone.getDescription());
        System.out.println("Total Power Usage: " + fireDrone.getPowerUsage());
        fireDrone.navigate();

        // TEMPLATE
        EmergencyResponseTemplate fireResponse = new FireEmergencyResponse();
        fireResponse.executeMission();


        /* ================= MEDICAL EMERGENCY ================= */

        // FACTORY
        Drone medicalDrone = new MedicalDrone();

        // DECORATOR
        medicalDrone = new MedicalKitDecorator(medicalDrone);

        // STRATEGY
        medicalDrone.setNavigationStrategy(new ShortestPathNavigation());

        System.out.println("\nDrone Description: " + medicalDrone.getDescription());
        System.out.println("Total Power Usage: " + medicalDrone.getPowerUsage());
        medicalDrone.navigate();

        // TEMPLATE
        EmergencyResponseTemplate medicalResponse = new MedicalEmergencyResponse();
        medicalResponse.executeMission();
    }
}
