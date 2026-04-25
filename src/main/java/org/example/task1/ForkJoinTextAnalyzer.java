package org.example.task1;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinTextAnalyzer {

    private static final int THRESHOLD = 50_000;

    private final String[] words;

    public ForkJoinTextAnalyzer(String text) {
        this.words = text.split("\\s+");
    }

    public ForkJoinTextAnalyzer(String[] words) {
        this.words = words;
    }

    public WordLengthStats analyze() {
        return ForkJoinPool.commonPool().invoke(new AnalyzeTask(words, 0, words.length));
    }

    private static class AnalyzeTask extends RecursiveTask<WordLengthStats> {

        private final String[] words;
        private final int from;
        private final int to;

        AnalyzeTask(String[] words, int from, int to) {
            this.words = words;
            this.from = from;
            this.to = to;
        }

        @Override
        protected WordLengthStats compute() {
            if (to - from <= THRESHOLD)
                return computeDirectly();

            int mid = from + (to - from) / 2;
            AnalyzeTask left = new AnalyzeTask(words, from, mid);
            AnalyzeTask right = new AnalyzeTask(words, mid, to);

            left.fork();
            WordLengthStats rightResult = right.compute();
            WordLengthStats leftResult = left.join();

            return WordLengthStats.merge(leftResult, rightResult);
        }

        private WordLengthStats computeDirectly() {
            long count = 0;
            long sum = 0;
            long sumOfSquares = 0;
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            long[] histogram = new long[WordLengthStats.MAX_LEN];

            for (int i = from; i < to; i++) {
                String word = words[i];
                if (word.isEmpty())
                    continue;
                int len = word.length();
                count++;
                sum += len;
                sumOfSquares += (long) len * len;
                if (len < min)
                    min = len;
                if (len > max)
                    max = len;
                if (len < WordLengthStats.MAX_LEN)
                    histogram[len]++;
            }

            if (count == 0)
                return new WordLengthStats(0, 0, 0, 0, 0, new long[WordLengthStats.MAX_LEN]);
            return new WordLengthStats(count, sum, sumOfSquares, min, max, histogram);
        }
    }
}
