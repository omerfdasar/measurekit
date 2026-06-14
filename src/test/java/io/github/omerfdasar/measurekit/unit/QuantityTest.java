package io.github.omerfdasar.measurekit.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class QuantityTest {

    @Test
    void inConvertsValue() {
        Quantity<LengthUnit> q = Quantity.of(1, LengthUnit.KILOMETER);
        assertEquals(1000.0, q.in(LengthUnit.METER), 1e-9);
    }

    @Test
    void toReturnsNewConvertedQuantityAndIsImmutable() {
        Quantity<LengthUnit> km = Quantity.of(1, LengthUnit.KILOMETER);
        Quantity<LengthUnit> m = km.to(LengthUnit.METER);

        assertNotSame(km, m);
        assertEquals(1000.0, m.value(), 1e-9);
        assertEquals(LengthUnit.METER, m.unit());
        // original unchanged
        assertEquals(1.0, km.value(), 1e-9);
        assertEquals(LengthUnit.KILOMETER, km.unit());
    }

    @Test
    void equalsAndHashCode() {
        Quantity<MassUnit> a = Quantity.of(2.5, MassUnit.KILOGRAM);
        Quantity<MassUnit> b = Quantity.of(2.5, MassUnit.KILOGRAM);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void nullUnitThrows() {
        assertThrows(NullPointerException.class, () -> Quantity.of(1, null));
    }

    @Test
    void toStringIncludesSymbol() {
        assertEquals("5.0 km", Quantity.of(5, LengthUnit.KILOMETER).toString());
    }
}
