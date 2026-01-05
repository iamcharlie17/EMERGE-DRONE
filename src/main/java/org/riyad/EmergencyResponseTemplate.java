package org.riyad;

public abstract class EmergencyResponseTemplate {

    public final void executeMission() {
        receiveAlert();
        assignDrone();
        preparePayload();
        startMission();
        generateReport();
    }

    protected void receiveAlert() {
        System.out.println("Emergency alert received.");
    }

    protected abstract void assignDrone();
    protected abstract void preparePayload();

    protected void startMission() {
        System.out.println("Mission started.");
    }

    protected void generateReport() {
        System.out.println("Mission report generated.");
    }
}
