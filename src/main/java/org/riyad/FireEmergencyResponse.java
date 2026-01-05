package org.riyad;

public class FireEmergencyResponse extends EmergencyResponseTemplate {

    @Override
    protected void assignDrone() {
        System.out.println("Fire drone assigned.");
    }

    @Override
    protected void preparePayload() {
        System.out.println("Thermal payload prepared.");
    }
}
