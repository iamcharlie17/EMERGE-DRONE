package org.riyad;

public class MedicalEmergencyResponse extends EmergencyResponseTemplate {

    @Override
    protected void assignDrone() {
        System.out.println("Medical drone assigned.");
    }

    @Override
    protected void preparePayload() {
        System.out.println("Medical kit loaded.");
    }
}

