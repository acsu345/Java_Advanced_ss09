package com.traffic.simulator.app.concurrency;


import com.traffic.simulator.app.entity.traffic.TrafficLight;
import com.traffic.simulator.app.entity.vehicle.Vehicle;

public class VehicleTask implements Runnable {

    private final Vehicle vehicle;
    private final IntersectionLock intersectionLock;
    private final TrafficLight trafficLight;

    public VehicleTask(Vehicle vehicle,
                       IntersectionLock intersectionLock,
                       TrafficLight trafficLight) {
        this.vehicle = vehicle;
        this.intersectionLock = intersectionLock;
        this.trafficLight = trafficLight;
    }

    @Override
    public void run() {
        try {

            approachIntersection();

            intersectionLock.enterIntersection(vehicle);

            vehicle.move();

            Thread.sleep(1000);

            intersectionLock.leaveIntersection(vehicle);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void approachIntersection() throws InterruptedException {

        while (!trafficLight.isGreen()) {
            System.out.println("Xe " + vehicle.getId() + " đang chờ đèn đỏ");
            Thread.sleep(500);
        }

        System.out.println("Xe " + vehicle.getId() + " đang tiến vào giao lộ");
    }
}