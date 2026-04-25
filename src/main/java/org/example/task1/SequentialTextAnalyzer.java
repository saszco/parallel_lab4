package org.example.task1;

public class SequentialTextAnalyzer {

    private final String[] words;

    public SequentialTextAnalyzer(String text) {
        this.words = text.split("\\s+");
    }

    public SequentialTextAnalyzer(String[] words) {
        this.words = words;
    }

    public WordLengthStats analyze() {
        long count = 0;
        long sum = 0;
        long sumOfSquares = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        long[] histogram = new long[WordLengthStats.MAX_LEN];

        for (String word : words) {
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
