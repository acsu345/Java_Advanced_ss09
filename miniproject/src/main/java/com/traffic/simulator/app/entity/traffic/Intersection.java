package com.traffic.simulator.app.entity.traffic;

import com.traffic.simulator.app.entity.vehicle.Vehicle;

import java.util.concurrent.Semaphore;

public class Intersection {

    private final Semaphore semaphore;

    public Intersection(int maxVehicles) {
        this.semaphore = new Semaphore(maxVehicles);
    }
    public void requestEntry(Vehicle vehicle) {
        try {
            System.out.println("Xe " + vehicle.getType() + " #" + vehicle.getId() + " đang chờ...");

            semaphore.acquire();

            System.out.println("Xe " + vehicle.getType() + " #" + vehicle.getId() + " đã vào giao lộ");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public void release(Vehicle vehicle) {
        System.out.println("⬅Xe " + vehicle.getType() + " #" + vehicle.getId() + " đã ra khỏi giao lộ");
        semaphore.release(); // trả slot
    }
}
