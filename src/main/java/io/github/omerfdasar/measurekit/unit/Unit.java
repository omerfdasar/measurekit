package io.github.omerfdasar.measurekit.unit;

/**
 * A unit of measurement that can be converted to and from a common
 * <em>base unit</em> for its dimension (for example metres for length,
 * kilograms for mass, or degrees Celsius for temperature).
 *
 * <p>By routing every conversion through a single base unit, converting
 * between any two units of the same dimension only requires
 * {@code from.toBase(value)} followed by {@code to.fromBase(...)}. This is
 * exactly what {@link Converter#convert(double, Enum, Enum)} does.</p>
 *
 * @see Converter
 * @see LengthUnit
 * @see MassUnit
 * @see TemperatureUnit
 */
public interface Unit {

    /**
     * Converts a value expressed in this unit into the dimension's base unit.
     *
     * @param value the amount in this unit
     * @return the equivalent amount in the base unit
     */
    double toBase(double value);

    /**
     * Converts a value expressed in the dimension's base unit into this unit.
     *
     * @param baseValue the amount in the base unit
     * @return the equivalent amount in this unit
     */
    double fromBase(double baseValue);

    /**
     * Returns the conventional short symbol for this unit (e.g. {@code "km"},
     * {@code "lb"}, {@code "°C"}).
     *
     * @return the unit's display symbol
     */
    String symbol();
}
