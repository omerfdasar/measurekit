package io.github.omerfdasar.measurekit.unit;

import java.util.Objects;

/**
 * Stateless helper for converting a value between two units of the
 * <em>same</em> dimension.
 *
 * <p>The generic bound {@code <U extends Enum<U> & Unit>} guarantees at
 * <strong>compile time</strong> that both arguments belong to the same unit
 * enum. Mixing dimensions simply will not compile:</p>
 * <pre>{@code
 * Converter.convert(5, LengthUnit.METER, LengthUnit.FOOT);   // OK
 * Converter.convert(5, LengthUnit.METER, MassUnit.POUND);    // compile error
 * }</pre>
 */
public final class Converter {

    /** This class only exposes static helpers and must not be instantiated. */
    private Converter() {
        throw new AssertionError("No instances of Converter");
    }

    /**
     * Converts {@code value} from one unit to another within the same dimension.
     *
     * @param value the amount expressed in {@code from}
     * @param from  the unit the value is currently in
     * @param to    the unit to convert into
     * @param <U>   the shared unit type (e.g. {@link LengthUnit})
     * @return the value expressed in {@code to}
     * @throws NullPointerException if {@code from} or {@code to} is {@code null}
     */
    public static <U extends Enum<U> & Unit> double convert(double value, U from, U to) {
        Objects.requireNonNull(from, "from unit must not be null");
        Objects.requireNonNull(to, "to unit must not be null");
        return to.fromBase(from.toBase(value));
    }
}
