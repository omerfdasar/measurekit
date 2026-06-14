package io.github.omerfdasar.measurekit.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MathUtilsTest {

    @Test
    void gcdAndLcm() {
        assertEquals(12, MathUtils.gcd(48, 36));
        assertEquals(6, MathUtils.gcd(-54, 24));
        assertEquals(0, MathUtils.gcd(0, 0));
        assertEquals(12, MathUtils.lcm(4, 6));
        assertEquals(0, MathUtils.lcm(5, 0));
    }

    @Test
    void factorial() {
        assertEquals(1, MathUtils.factorial(0));
        assertEquals(120, MathUtils.factorial(5));
        assertEquals(3_628_800, MathUtils.factorial(10));
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(-1));
        assertThrows(ArithmeticException.class, () -> MathUtils.factorial(25));
    }

    @Test
    void isPrime() {
        assertFalse(MathUtils.isPrime(1));
        assertTrue(MathUtils.isPrime(2));
        assertTrue(MathUtils.isPrime(97));
        assertFalse(MathUtils.isPrime(100));
        assertTrue(MathUtils.isPrime(7919));
    }

    @Test
    void clamp() {
        assertEquals(5.0, MathUtils.clamp(5, 0, 10), 1e-9);
        assertEquals(0.0, MathUtils.clamp(-3, 0, 10), 1e-9);
        assertEquals(10.0, MathUtils.clamp(42, 0, 10), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> MathUtils.clamp(1, 10, 0));
    }

    @Test
    void round() {
        assertEquals(3.14, MathUtils.round(3.14159, 2), 1e-9);
        assertEquals(3.0, MathUtils.round(2.5, 0), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> MathUtils.round(1.0, -1));
    }
}
