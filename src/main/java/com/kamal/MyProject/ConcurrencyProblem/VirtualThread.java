package com.kamal.MyProject.ConcurrencyProblem;

import java.util.concurrent.Executors;

public class VirtualThread {
    public static void main(String[] args) {

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // Submit 1 million tasks
            for (int i = 0; i < 1_00; i++) {
                int taskId = i;
                executor.submit(() -> {
                    // Simulating I/O operation
                    Thread.sleep(1000);
                    System.out.println("Task " + taskId + " on " +
                            Thread.currentThread());
                    return null;
                });
            }
        } // Executor waits for all tasks to complete
    }
    }



