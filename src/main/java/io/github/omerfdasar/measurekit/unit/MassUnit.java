package io.github.omerfdasar.measurekit.unit;

/**
 * Units of mass. The base unit for this dimension is the <strong>kilogram</strong>.
 *
 * <p>Each constant stores how many kilograms make up one of that unit:</p>
 * <pre>{@code
 * double pounds = Converter.convert(10, MassUnit.KILOGRAM, MassUnit.POUND); // 22.04...
 * }</pre>
 */
public enum MassUnit implements Unit {

    MILLIGRAM(0.000_001, "mg"),
    GRAM(0.001, "g"),
    KILOGRAM(1.0, "kg"),
    TONNE(1000.0, "t"),
    OUNCE(0.028_349_523_125, "oz"),
    POUND(0.453_592_37, "lb"),
    STONE(6.350_293_18, "st");

    private final double kilogramsPerUnit;
    private final String symbol;

    MassUnit(double kilogramsPerUnit, String symbol) {
        this.kilogramsPerUnit = kilogramsPerUnit;
        this.symbol = symbol;
    }

    @Override
    public double toBase(double value) {
        return value * kilogramsPerUnit;
    }

    @Override
    public double fromBase(double baseValue) {
        return baseValue / kilogramsPerUnit;
    }

    @Override
    public String symbol() {
        return symbol;
    }
}
