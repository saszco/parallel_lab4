package org.example;

public class Bench {

    private static final int WARMUP = 1;
    private static final int RUNS   = 5;

    public static double measure(Runnable task) {
        for (int i = 0; i < WARMUP; i++) task.run();

        long total = 0;
        for (int i = 0; i < RUNS; i++) {
            long t = System.nanoTime();
            task.run();
            total += System.nanoTime() - t;
        }
        return (total / RUNS) / 1_000_000.0;
    }
}
