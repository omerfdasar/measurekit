package io.github.omerfdasar.measurekit.unit;

/**
 * Units of length. The base unit for this dimension is the <strong>metre</strong>.
 *
 * <p>Each constant stores how many metres make up one of that unit, which keeps
 * the conversion logic trivial and accurate:</p>
 * <pre>{@code
 * double feet = Converter.convert(100, LengthUnit.METER, LengthUnit.FOOT); // 328.08...
 * }</pre>
 */
public enum LengthUnit implements Unit {

    MILLIMETER(0.001, "mm"),
    CENTIMETER(0.01, "cm"),
    METER(1.0, "m"),
    KILOMETER(1000.0, "km"),
    INCH(0.0254, "in"),
    FOOT(0.3048, "ft"),
    YARD(0.9144, "yd"),
    MILE(1609.344, "mi");

    private final double metersPerUnit;
    private final String symbol;

    LengthUnit(double metersPerUnit, String symbol) {
        this.metersPerUnit = metersPerUnit;
        this.symbol = symbol;
    }

    @Override
    public double toBase(double value) {
        return value * metersPerUnit;
    }

    @Override
    public double fromBase(double baseValue) {
        return baseValue / metersPerUnit;
    }

    @Override
    public String symbol() {
        return symbol;
    }
}
