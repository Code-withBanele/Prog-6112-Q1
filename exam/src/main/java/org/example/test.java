package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class test {

    private Operations operations;
    private int[][] testData;
    private final double DELTA = 0.0001; // Tolerance for double comparison

    @BeforeEach
    void setUp() {
        operations = new Operations();
        // The operations data from the table (Year 1 and Year 2 data)
        testData = new int[][]{
                {320, 175, 380},
                {210, 125, 360}
        };
    }

    /**
     * Test Name: TotalOperations_ReturnsValue
     * Test Purpose: Supply the operations data to the TotalOperations method.
     * The test will determine that the correct total operations value is returned
     * from the TotalOperations method in the Operations class.
     */
    @Test
    void TotalOperations_ReturnsValue() {
        // Calculate the expected total: 320+175+380+210+125+360 = 1570
        int expectedTotal = 1570;
        int actualTotal = operations.TotalOperations(testData);

        // Assert that the actual result matches the expected result
        assertEquals(expectedTotal, actualTotal,
                "TotalOperations should return 1570 for the given data.");
    }

    /**
     * Test Name: AverageOperations_ReturnsValue
     * Test Purpose: Supply the operations data to the AverageOperations method.
     * The test will determine that the correct average operations value is returned
     * from the AverageOperations method in the Operations class.
     */
    @Test
    void AverageOperations_ReturnsValue() {
        // Calculate the expected average: 1570 / 6 = 261.6666...
        double expectedAverage = 1570.0 / 6.0;
        double actualAverage = operations.AverageOperations(testData);

        // Assert that the actual result matches the expected result within tolerance
        assertEquals(expectedAverage, actualAverage, DELTA,
                "AverageOperations should return approximately 261.6666 for the given data.");
    }
}