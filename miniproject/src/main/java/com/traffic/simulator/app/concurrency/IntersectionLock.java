 package com.traffic.simulator.app.concurrency;

import com.traffic.simulator.app.entity.vehicle.Vehicle;

import java.util.concurrent.locks.ReentrantLock;


public class IntersectionLock {

    private final ReentrantLock lock = new ReentrantLock(true);

    public void enterIntersection(Vehicle vehicle) {
        lock.lock();
        System.out.println("Xe " + vehicle.getId() + " đã VÀO giao lộ");
    }

    public void leaveIntersection(Vehicle vehicle) {
        System.out.println("Xe " + vehicle.getId() + " đã RA khỏi giao lộ");
        lock.unlock();
    }
}