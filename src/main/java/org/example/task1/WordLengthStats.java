package org.example.task1;

public class WordLengthStats {

    static final int MAX_LEN = 64;

    private final long count;
    private final long sum;
    private final long sumOfSquares;
    private final int min;
    private final int max;
    private final long[] histogram;

    public WordLengthStats(long count, long sum, long sumOfSquares, int min, int max, long[] histogram) {
        this.count = count;
        this.sum = sum;
        this.sumOfSquares = sumOfSquares;
        this.min = min;
        this.max = max;
        this.histogram = histogram;
    }

    public static WordLengthStats merge(WordLengthStats a, WordLengthStats b) {
        if (a.count == 0)
            return b;
        if (b.count == 0)
            return a;

        long[] hist = new long[MAX_LEN];
        for (int i = 0; i < MAX_LEN; i++)
            hist[i] = a.histogram[i] + b.histogram[i];

        return new WordLengthStats(
                a.count + b.count,
                a.sum + b.sum,
                a.sumOfSquares + b.sumOfSquares,
                Math.min(a.min, b.min),
                Math.max(a.max, b.max),
                hist);
    }

    public long getCount() {
        return count;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public long[] getHistogram() {
        return histogram;
    }

    public double getMean() {
        return count == 0 ? 0.0 : (double) sum / count;
    }

    public double getVariance() {
        if (count == 0)
            return 0.0;
        double mean = getMean();
        return (double) sumOfSquares / count - mean * mean;
    }

    public double getStdDev() {
        return Math.sqrt(getVariance());
    }

    public void printHistogram() {
        System.out.println("  histogram:");
        for (int len = min; len <= max; len++) {
            double pct = histogram[len] * 100.0 / count;
            System.out.printf("    %2d: %6.2f%%  %s%n", len, pct, "#".repeat((int) pct));
        }
    }

    @Override
    public String toString() {
        return String.format(
                "count=%d mean=%.3f stddev=%.3f",
                count, getMean(), getStdDev());
    }
}
