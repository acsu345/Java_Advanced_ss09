package com.traffic.simulator.app.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadManager {

    private final ExecutorService executor;

    public ThreadManager(int threadCount) {
        this.executor = Executors.newFixedThreadPool(threadCount);
    }

    public void submitTask(Runnable task) {
        executor.submit(task);
    }

    public void shutdown() {
        executor.shutdown();
    }
}