package com.traffic.simulator.app.entity.vehicle;

public class PriorityVehicle extends Vehicle {

    public PriorityVehicle(String id, VehicleType type, int speed) {
        super(id, type, speed, 10);
    }

    @Override
    public boolean isPriorityVehicle() {
        return true;
    }

    @Override
    public void crossIntersection() {
        setStatus(VehicleStatus.CROSSING);
        System.out.println(getDisplayName() + " đang đi qua ngã tư với quyền ưu tiên.");

        setStatus(VehicleStatus.PASSED);
        System.out.println(getDisplayName() + " đã đi qua ngã tư an toàn.");
    }

    @Override
    public String getDescription() {
        return "Xe ưu tiên - " + getDisplayName() + ", tốc độ: " + getSpeed();
    }
}

