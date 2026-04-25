package org.example.task1;

import org.example.Bench;
import org.example.TextUtils;

public class Task1Demo {

    public static void main(String[] args) {
        int processors = Runtime.getRuntime().availableProcessors();
        System.out.println("processors: " + processors);

        int[] sizes = { 1_000_000, 5_000_000, 10_000_000 };

        for (int wordCount : sizes) {
            String[] words = TextUtils.generateText(wordCount).split("\\s+");

            WordLengthStats stats = new SequentialTextAnalyzer(words).analyze();

            double seqAvg = Bench.measure(() -> new SequentialTextAnalyzer(words).analyze());
            double fjAvg = Bench.measure(() -> new ForkJoinTextAnalyzer(words).analyze());

            double speedup = seqAvg / Math.max(fjAvg, 0.01);
            double efficiency = speedup / processors;

            System.out.println("words: " + wordCount + " | " + stats);
            stats.printHistogram();
            System.out.printf("  sequential : %.2f ms%n", seqAvg);
            System.out.printf("  forkjoin   : %.2f ms%n", fjAvg);
            System.out.printf("  speedup    : %.2fx%n", speedup);
            System.out.printf("  efficiency : %.2f%n", efficiency);
        }
    }
}
