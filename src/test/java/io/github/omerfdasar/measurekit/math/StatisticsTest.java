package io.github.omerfdasar.measurekit.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StatisticsTest {

    private static final double EPS = 1e-9;

    @Test
    void basicAggregates() {
        double[] data = {2, 4, 6, 8};
        assertEquals(20.0, Statistics.sum(data), EPS);
        assertEquals(5.0, Statistics.mean(data), EPS);
        assertEquals(2.0, Statistics.min(data), EPS);
        assertEquals(8.0, Statistics.max(data), EPS);
        assertEquals(6.0, Statistics.range(data), EPS);
    }

    @Test
    void medianOddAndEven() {
        assertEquals(5.0, Statistics.median(1, 5, 9), EPS);
        assertEquals(4.0, Statistics.median(2, 6, 1, 7), EPS); // sorted: 1,2,6,7 -> (2+6)/2
    }

    @Test
    void varianceAndStdDev() {
        double[] data = {2, 4, 4, 4, 5, 5, 7, 9};
        assertEquals(4.0, Statistics.populationVariance(data), EPS);
        assertEquals(2.0, Statistics.populationStandardDeviation(data), EPS);
        // sample variance uses N-1 = 7 as divisor
        assertEquals(32.0 / 7.0, Statistics.sampleVariance(data), EPS);
    }

    @Test
    void percentile() {
        double[] data = {1, 2, 3, 4, 5};
        assertEquals(1.0, Statistics.percentile(0, data), EPS);
        assertEquals(5.0, Statistics.percentile(100, data), EPS);
        assertEquals(3.0, Statistics.percentile(50, data), EPS);
    }

    @Test
    void emptyOrNullThrows() {
        assertThrows(IllegalArgumentException.class, Statistics::mean);
        assertThrows(IllegalArgumentException.class, () -> Statistics.mean((double[]) null));
    }

    @Test
    void sampleVarianceNeedsTwoValues() {
        assertThrows(IllegalArgumentException.class, () -> Statistics.sampleVariance(42));
    }

    @Test
    void percentileOutOfRangeThrows() {
        assertThrows(IllegalArgumentException.class, () -> Statistics.percentile(150, 1, 2, 3));
    }
}
