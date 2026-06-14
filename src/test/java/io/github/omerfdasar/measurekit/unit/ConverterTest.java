package io.github.omerfdasar.measurekit.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ConverterTest {

    private static final double EPS = 1e-9;

    @Test
    void convertsLength() {
        assertEquals(1000.0, Converter.convert(1, LengthUnit.KILOMETER, LengthUnit.METER), EPS);
        assertEquals(12.0, Converter.convert(1, LengthUnit.FOOT, LengthUnit.INCH), EPS);
        assertEquals(1.0, Converter.convert(1, LengthUnit.MILE, LengthUnit.MILE), EPS);
    }

    @Test
    void convertsMass() {
        assertEquals(1000.0, Converter.convert(1, MassUnit.KILOGRAM, MassUnit.GRAM), EPS);
        assertEquals(16.0, Converter.convert(1, MassUnit.POUND, MassUnit.OUNCE), 1e-6);
    }

    @Test
    void convertsTemperature() {
        assertEquals(212.0,
                Converter.convert(100, TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT), EPS);
        assertEquals(0.0,
                Converter.convert(273.15, TemperatureUnit.KELVIN, TemperatureUnit.CELSIUS), EPS);
        assertEquals(32.0,
                Converter.convert(0, TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT), EPS);
    }

    @Test
    void roundTripReturnsOriginal() {
        double meters = Converter.convert(
                Converter.convert(123.456, LengthUnit.METER, LengthUnit.MILE),
                LengthUnit.MILE, LengthUnit.METER);
        assertEquals(123.456, meters, 1e-6);
    }

    @Test
    void nullUnitThrows() {
        assertThrows(NullPointerException.class,
                () -> Converter.convert(1, null, LengthUnit.METER));
        assertThrows(NullPointerException.class,
                () -> Converter.convert(1, LengthUnit.METER, null));
    }
}
