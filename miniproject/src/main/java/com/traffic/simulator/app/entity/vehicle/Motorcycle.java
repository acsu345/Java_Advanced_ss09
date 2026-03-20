package com.traffic.simulator.app.entity.vehicle;

public class Motorcycle extends StandardVehicle {

    public Motorcycle(String id, int speed) {
        super(id, VehicleType.MOTORCYCLE, speed);
    }

    @Override
    public String getDescription() {
        return "Xe máy - " + getDisplayName() + ", tốc độ: " + getSpeed();
    }
}