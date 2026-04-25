package org.example.task2;

public class SequentialMultiplier {

    private final double[][] matrixA;
    private final double[][] matrixB;
    private final int size;

    public SequentialMultiplier(double[][] matrixA, double[][] matrixB) {
        this.matrixA = matrixA;
        this.matrixB = matrixB;
        this.size = matrixA.length;
    }

    public double[][] run() {
        double[][] result = new double[size][size];

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                double sum = 0;
                for (int k = 0; k < size; k++) {
                    sum += matrixA[row][k] * matrixB[k][col];
                }
                result[row][col] = sum;
            }
        }

        return result;
    }
}
