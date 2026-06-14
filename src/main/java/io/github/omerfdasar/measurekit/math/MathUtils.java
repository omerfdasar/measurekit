package io.github.omerfdasar.measurekit.math;

/**
 * General-purpose integer and floating-point math helpers that the JDK does not
 * provide out of the box.
 */
public final class MathUtils {

    private MathUtils() {
        throw new AssertionError("No instances of MathUtils");
    }

    /**
     * Returns the greatest common divisor of two integers using the Euclidean
     * algorithm. The result is always non-negative; {@code gcd(0, 0)} is 0.
     *
     * @param a the first value
     * @param b the second value
     * @return the greatest common divisor of {@code |a|} and {@code |b|}
     */
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Returns the least common multiple of two integers. {@code lcm(x, 0)} is 0.
     *
     * @param a the first value
     * @param b the second value
     * @return the least common multiple of {@code |a|} and {@code |b|}
     * @throws ArithmeticException if the result overflows a {@code long}
     */
    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(Math.multiplyExact(a / gcd(a, b), b));
    }

    /**
     * Returns {@code n!} (factorial).
     *
     * @param n a non-negative integer
     * @return {@code n} factorial
     * @throws IllegalArgumentException if {@code n} is negative
     * @throws ArithmeticException      if the result overflows a {@code long}
     *                                  (i.e. {@code n > 20})
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative, was " + n);
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result = Math.multiplyExact(result, i);
        }
        return result;
    }

    /**
     * Tests whether {@code n} is a prime number.
     *
     * @param n the value to test
     * @return {@code true} if {@code n} is prime, otherwise {@code false}
     */
    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        if (n % 2 == 0) {
            return n == 2;
        }
        if (n % 3 == 0) {
            return n == 3;
        }
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Constrains {@code value} to the inclusive range {@code [min, max]}.
     *
     * @param value the value to clamp
     * @param min   the lower bound
     * @param max   the upper bound
     * @return {@code value} clamped into the range
     * @throws IllegalArgumentException if {@code min > max}
     */
    public static double clamp(double value, double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException(
                    "min (" + min + ") must not be greater than max (" + max + ")");
        }
        return Math.max(min, Math.min(max, value));
    }

    /**
     * Rounds {@code value} to the given number of decimal places using
     * half-up rounding.
     *
     * @param value    the value to round
     * @param decimals the number of decimal places (must be non-negative)
     * @return the rounded value
     * @throws IllegalArgumentException if {@code decimals} is negative
     */
    public static double round(double value, int decimals) {
        if (decimals < 0) {
            throw new IllegalArgumentException(
                    "decimals must be non-negative, was " + decimals);
        }
        double factor = Math.pow(10, decimals);
        return Math.round(value * factor) / factor;
    }
}
