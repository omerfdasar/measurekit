package io.github.omerfdasar.measurekit.math;

import java.util.Arrays;

/**
 * Descriptive-statistics helpers over arrays of {@code double} values.
 *
 * <p>All methods are pure and stateless. Methods that require at least one
 * observation throw {@link IllegalArgumentException} on a {@code null} or empty
 * input rather than returning a misleading {@code NaN}.</p>
 */
public final class Statistics {

    private Statistics() {
        throw new AssertionError("No instances of Statistics");
    }

    /**
     * Returns the sum of all values.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the arithmetic sum
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double sum(double... values) {
        requireNonEmpty(values);
        double total = 0.0;
        for (double v : values) {
            total += v;
        }
        return total;
    }

    /**
     * Returns the arithmetic mean (average) of the values.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the mean
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double mean(double... values) {
        requireNonEmpty(values);
        return sum(values) / values.length;
    }

    /**
     * Returns the smallest value.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the minimum
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double min(double... values) {
        requireNonEmpty(values);
        double m = values[0];
        for (double v : values) {
            m = Math.min(m, v);
        }
        return m;
    }

    /**
     * Returns the largest value.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the maximum
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double max(double... values) {
        requireNonEmpty(values);
        double m = values[0];
        for (double v : values) {
            m = Math.max(m, v);
        }
        return m;
    }

    /**
     * Returns the range, i.e. {@code max - min}.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the range
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double range(double... values) {
        requireNonEmpty(values);
        return max(values) - min(values);
    }

    /**
     * Returns the median. For an even number of observations the median is the
     * average of the two middle values.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the median
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double median(double... values) {
        requireNonEmpty(values);
        double[] sorted = values.clone();
        Arrays.sort(sorted);
        int mid = sorted.length / 2;
        if (sorted.length % 2 == 0) {
            return (sorted[mid - 1] + sorted[mid]) / 2.0;
        }
        return sorted[mid];
    }

    /**
     * Returns the population variance (divisor {@code N}).
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the population variance
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double populationVariance(double... values) {
        requireNonEmpty(values);
        double mean = mean(values);
        double sumSquares = 0.0;
        for (double v : values) {
            double diff = v - mean;
            sumSquares += diff * diff;
        }
        return sumSquares / values.length;
    }

    /**
     * Returns the sample variance (divisor {@code N - 1}, Bessel's correction).
     *
     * @param values the data set (must contain at least two observations)
     * @return the sample variance
     * @throws IllegalArgumentException if fewer than two values are supplied
     */
    public static double sampleVariance(double... values) {
        requireNonEmpty(values);
        if (values.length < 2) {
            throw new IllegalArgumentException(
                    "Sample variance requires at least two values");
        }
        double mean = mean(values);
        double sumSquares = 0.0;
        for (double v : values) {
            double diff = v - mean;
            sumSquares += diff * diff;
        }
        return sumSquares / (values.length - 1);
    }

    /**
     * Returns the population standard deviation.
     *
     * @param values the data set (must be non-null and non-empty)
     * @return the population standard deviation
     * @throws IllegalArgumentException if {@code values} is null or empty
     */
    public static double populationStandardDeviation(double... values) {
        return Math.sqrt(populationVariance(values));
    }

    /**
     * Returns the sample standard deviation.
     *
     * @param values the data set (must contain at least two observations)
     * @return the sample standard deviation
     * @throws IllegalArgumentException if fewer than two values are supplied
     */
    public static double sampleStandardDeviation(double... values) {
        return Math.sqrt(sampleVariance(values));
    }

    /**
     * Returns the value at the given percentile using linear interpolation
     * between the closest ranks.
     *
     * @param percentile a value in the inclusive range {@code [0, 100]}
     * @param values     the data set (must be non-null and non-empty)
     * @return the interpolated percentile value
     * @throws IllegalArgumentException if {@code values} is null/empty or the
     *                                  percentile is outside {@code [0, 100]}
     */
    public static double percentile(double percentile, double... values) {
        requireNonEmpty(values);
        if (percentile < 0.0 || percentile > 100.0) {
            throw new IllegalArgumentException(
                    "percentile must be between 0 and 100, was " + percentile);
        }
        double[] sorted = values.clone();
        Arrays.sort(sorted);
        if (sorted.length == 1) {
            return sorted[0];
        }
        double rank = percentile / 100.0 * (sorted.length - 1);
        int lower = (int) Math.floor(rank);
        int upper = (int) Math.ceil(rank);
        double fraction = rank - lower;
        return sorted[lower] + fraction * (sorted[upper] - sorted[lower]);
    }

    private static void requireNonEmpty(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException(
                    "values must not be null or empty");
        }
    }
}
