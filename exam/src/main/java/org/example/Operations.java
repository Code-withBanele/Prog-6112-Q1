package org.example;

import java.util.Arrays;

public class Operations implements IOperation {

    /**
     * Calculates the total sum of all operations in the 2D array.
     */
    @Override
    public int TotalOperations(int[][] operations) {
        // Flatten the 2D array into a stream of integers and sum them up
        return Arrays.stream(operations)
                .flatMapToInt(Arrays::stream)
                .sum();
    }

    /**
     * Calculates the average number of operations.
     */
    @Override
    public double AverageOperations(int[][] operations) {
        int total = TotalOperations(operations);
        // Calculate the total number of elements (quarters * years)
        long count = Arrays.stream(operations)
                .mapToLong(row -> row.length)
                .sum();

        // Avoid division by zero
        if (count == 0) {
            return 0.0;
        }

        // Return the average, formatted to two decimal places for the required output
        return (double) total / count;
    }

    /**
     * Calculates the maximum number of operations.
     */
    @Override
    public int MaxOperations(int[][] operations) {
        // Find the maximum value across all rows in the 2D array
        return Arrays.stream(operations)
                .flatMapToInt(Arrays::stream)
                .max()
                .orElse(0); // Return 0 if the array is empty
    }

    /**
     * Calculates the minimum number of operations.
     */
    @Override
    public int MinOperations(int[][] operations) {
        // Find the minimum value across all rows in the 2D array
        return Arrays.stream(operations)
                .flatMapToInt(Arrays::stream)
                .min()
                .orElse(0); // Return 0 if the array is empty
    }
}
