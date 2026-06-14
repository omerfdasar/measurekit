package io.github.omerfdasar.measurekit.unit;

import java.util.Objects;

/**
 * An immutable amount paired with its unit, e.g. {@code 5 km} or {@code 80 °F}.
 *
 * <p>{@code Quantity} offers a fluent, object-oriented alternative to calling
 * {@link Converter} directly:</p>
 * <pre>{@code
 * Quantity<LengthUnit> marathon = Quantity.of(42.195, LengthUnit.KILOMETER);
 * double miles = marathon.in(LengthUnit.MILE);          // 26.21...
 * Quantity<LengthUnit> inMiles = marathon.to(LengthUnit.MILE);
 * }</pre>
 *
 * @param <U> the unit type this quantity is measured in
 */
public final class Quantity<U extends Enum<U> & Unit> {

    private final double value;
    private final U unit;

    /**
     * Creates a quantity.
     *
     * @param value the numeric amount
     * @param unit  the unit the amount is expressed in
     * @throws NullPointerException if {@code unit} is {@code null}
     */
    public Quantity(double value, U unit) {
        this.value = value;
        this.unit = Objects.requireNonNull(unit, "unit must not be null");
    }

    /**
     * Static factory equivalent to {@link #Quantity(double, Enum)}, allowing the
     * compiler to infer the unit type for cleaner call sites.
     *
     * @param value the numeric amount
     * @param unit  the unit the amount is expressed in
     * @param <U>   the unit type
     * @return a new quantity
     */
    public static <U extends Enum<U> & Unit> Quantity<U> of(double value, U unit) {
        return new Quantity<>(value, unit);
    }

    /** @return the numeric amount in this quantity's current unit */
    public double value() {
        return value;
    }

    /** @return the unit this quantity is currently expressed in */
    public U unit() {
        return unit;
    }

    /**
     * Returns this quantity's numeric value expressed in {@code target}.
     *
     * @param target the unit to express the value in
     * @return the converted numeric value
     */
    public double in(U target) {
        return Converter.convert(value, unit, target);
    }

    /**
     * Returns a new {@code Quantity} representing the same amount in
     * {@code target} units. This object is left unchanged.
     *
     * @param target the unit to convert into
     * @return a new, converted quantity
     */
    public Quantity<U> to(U target) {
        return new Quantity<>(in(target), target);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Quantity<?> other)) {
            return false;
        }
        return Double.compare(value, other.value) == 0 && unit.equals(other.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value, unit);
    }

    @Override
    public String toString() {
        return value + " " + unit.symbol();
    }
}
