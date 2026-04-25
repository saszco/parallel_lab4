package org.example.task3;

import org.example.Bench;
import org.example.TextUtils;

import java.util.List;
import java.util.Set;

public class Task3Demo {

    public static void main(String[] args) {
        int[] docCounts = {4, 8, 16, 32};

        for (int count : docCounts) {
            List<String> docs = TextUtils.generateDocuments(count, 10_000);

            Set<String> seqResult = new SequentialCommonWordsFinder(docs).findCommonWords();
            Set<String> fjResult  = new ForkJoinCommonWordsFinder(docs).findCommonWords();

            double seqAvg = Bench.measure(() -> new SequentialCommonWordsFinder(docs).findCommonWords());
            double fjAvg  = Bench.measure(() -> new ForkJoinCommonWordsFinder(docs).findCommonWords());

            System.out.println("docs: " + count + ", common words: " + seqResult.size()
                    + ", match: " + seqResult.equals(fjResult));
            System.out.printf("  sequential : %.2f ms%n", seqAvg);
            System.out.printf("  forkjoin   : %.2f ms%n", fjAvg);
            System.out.printf("  speedup    : %.2fx%n", seqAvg / Math.max(fjAvg, 0.01));
        }
    }
}
