package com.traffic.simulator.app.monitor;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TrafficMonitor {

    // tổng xe đã qua
    private AtomicInteger totalPassed = new AtomicInteger(0);

    // số lần kẹt xe
    private AtomicInteger trafficJamCount = new AtomicInteger(0);

    // thống kê theo loại xe
    private Map<String, AtomicInteger> vehicleStats = new ConcurrentHashMap<>();


    public void vehiclePassed(String type) {
        totalPassed.incrementAndGet();

        vehicleStats.putIfAbsent(type, new AtomicInteger(0));
        vehicleStats.get(type).incrementAndGet();

        log("Xe " + type + " đã qua ngã tư");
    }

    public void trafficJamDetected() {
        trafficJamCount.incrementAndGet();
        log(" KẸT XE!");
    }

    public void log(String message) {
        System.out.println("[TIME " + System.currentTimeMillis() % 100000 + "] " + message);
    }


    public void printReport() {
        System.out.println("\n===== BÁO CÁO =====");
        System.out.println("Tổng xe qua: " + totalPassed.get());
        System.out.println("Số lần kẹt xe: " + trafficJamCount.get());

        System.out.println("\nChi tiết:");
        vehicleStats.forEach((k, v) -> {
            System.out.println(k + ": " + v.get());
        });
    }
}