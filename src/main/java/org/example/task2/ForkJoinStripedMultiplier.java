package org.example.task2;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class ForkJoinStripedMultiplier {

    private static final int THRESHOLD = 64;

    private final double[][] matrixA;
    private final double[][] matrixB;
    private final double[][] result;
    private final int size;

    public ForkJoinStripedMultiplier(double[][] matrixA, double[][] matrixB) {
        this.matrixA = matrixA;
        this.matrixB = matrixB;
        this.size = matrixA.length;
        this.result = new double[size][size];
    }

    public double[][] run() {
        ForkJoinPool.commonPool().invoke(new StripTask(0, size));
        return result;
    }

    private class StripTask extends RecursiveAction {

        private final int rowFrom;
        private final int rowTo;

        StripTask(int rowFrom, int rowTo) {
            this.rowFrom = rowFrom;
            this.rowTo   = rowTo;
        }

        @Override
        protected void compute() {
            if (rowTo - rowFrom <= THRESHOLD) {
                computeDirectly();
                return;
            }

            int mid = rowFrom + (rowTo - rowFrom) / 2;
            StripTask left  = new StripTask(rowFrom, mid);
            StripTask right = new StripTask(mid, rowTo);
            invokeAll(left, right);
        }

        private void computeDirectly() {
            for (int row = rowFrom; row < rowTo; row++) {
                for (int col = 0; col < size; col++) {
                    double sum = 0;
                    for (int k = 0; k < size; k++) {
                        sum += matrixA[row][k] * matrixB[k][col];
                    }
                    result[row][col] = sum;
                }
            }
        }
    }

    public static double[][] generateMatrix(int size) {
        double[][] matrix = new double[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = Math.random();
            }
        }
        return matrix;
    }

    public static boolean matricesAreEqual(double[][] a, double[][] b) {
        double epsilon = 1e-9;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (Math.abs(a[i][j] - b[i][j]) > epsilon) return false;
            }
        }
        return true;
    }
}
