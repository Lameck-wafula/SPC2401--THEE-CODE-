package com.kyu.campusgrade;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PerformanceTest {

    @Test
    void shouldHandleConcurrentTasks() throws InterruptedException {

        int[] workerCounts = {1, 2, 4, 8, 16};

        for (int workers : workerCounts) {

            ExecutorService executor =
                    Executors.newFixedThreadPool(workers);

            AtomicInteger completedTasks = new AtomicInteger(0);

            long startTime = System.nanoTime();

            for (int i = 0; i < 100; i++) {
                executor.submit(completedTasks::incrementAndGet);
            }

            executor.shutdown();

            assertTrue(executor.awaitTermination(10, TimeUnit.SECONDS));

            long endTime = System.nanoTime();

            assertEquals(100, completedTasks.get());

            long durationMs =
                    TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

            System.out.println(
                    "Workers: " + workers +
                    " | Completed: " + completedTasks.get() +
                    " | Time: " + durationMs + " ms"
            );
        }
    }
}
