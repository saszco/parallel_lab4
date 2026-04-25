package org.example.task2;

import org.example.Bench;

public class Task2Demo {

    public static void main(String[] args) {
        double[][] a = ForkJoinStripedMultiplier.generateMatrix(4);
        double[][] b = ForkJoinStripedMultiplier.generateMatrix(4);
        boolean ok = ForkJoinStripedMultiplier.matricesAreEqual(
                new SequentialMultiplier(a, b).run(),
                new ForkJoinStripedMultiplier(a, b).run());
        System.out.println("correct: " + ok);

        int[] sizes = {256, 512, 1024};

        for (int size : sizes) {
            double[][] ma = ForkJoinStripedMultiplier.generateMatrix(size);
            double[][] mb = ForkJoinStripedMultiplier.generateMatrix(size);

            double seqAvg = Bench.measure(() -> new SequentialMultiplier(ma, mb).run());
            double fjAvg  = Bench.measure(() -> new ForkJoinStripedMultiplier(ma, mb).run());

            System.out.println("size: " + size);
            System.out.printf("  sequential : %.2f ms%n", seqAvg);
            System.out.printf("  forkjoin   : %.2f ms%n", fjAvg);
            System.out.printf("  speedup    : %.2fx%n", seqAvg / Math.max(fjAvg, 0.01));
        }
    }
}
