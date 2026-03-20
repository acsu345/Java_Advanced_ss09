package com.traffic.simulator.app.entity.vehicle;

public class Car extends StandardVehicle {

    public Car(String id, int speed) {
        super(id, VehicleType.CAR, speed);
    }

    @Override
    public String getDescription() {
        return "Ô tô - " + getDisplayName() + ", tốc độ: " + getSpeed();
    }
}