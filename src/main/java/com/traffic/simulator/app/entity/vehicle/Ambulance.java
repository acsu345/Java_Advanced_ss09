package com.traffic.simulator.app.entity.vehicle;

public class Ambulance extends PriorityVehicle {

    public Ambulance(String id,int speed) {
        super(id, VehicleType.AMBULANCE, speed);
    }

    @Override
    public void move() {
        setStatus(VehicleStatus.MOVING);
        System.out.println(getDisplayName() + " đang di chuyển khẩn cấp đến ngã tư.");
    }

    @Override
    public void waitForGreen() {
        setStatus(VehicleStatus.WAITING);
        System.out.println(getDisplayName() + " đang chờ, có thể được ưu tiên vượt đèn.");
    }

    @Override
    public String getDescription() {
        return "Xe cứu thương - " + getDisplayName() +
                ", tốc độ: " + getSpeed() +
                ", ưu tiên cao";
    }
}