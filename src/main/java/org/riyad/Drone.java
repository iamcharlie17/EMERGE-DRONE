package org.riyad;

public abstract class Drone {
    protected NavigationStrategy navigationStrategy;

    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.navigationStrategy = strategy;
    }

    public void navigate() {
        if (navigationStrategy == null) {
            throw new IllegalStateException("NavigationStrategy not set");
        }
        navigationStrategy.navigate();
    }

    public abstract String getDescription();
    public abstract int getPowerUsage();
}
