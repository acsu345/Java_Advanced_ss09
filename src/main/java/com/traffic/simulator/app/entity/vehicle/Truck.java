package com.traffic.simulator.app.entity.vehicle;

public class Truck extends StandardVehicle {

    public Truck(String id, int speed) {
        super(id, VehicleType.TRUCK, speed);
    }

    @Override
    public String getDescription() {
        return "Xe tải - " + getDisplayName() + ", tốc độ: " + getSpeed();
    }
}