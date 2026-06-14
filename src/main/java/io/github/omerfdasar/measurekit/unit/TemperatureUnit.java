package io.github.omerfdasar.measurekit.unit;

/**
 * Units of temperature. The base unit for this dimension is
 * <strong>degrees Celsius</strong>.
 *
 * <p>Unlike length and mass, temperature scales do not share a common zero
 * point, so a simple multiplicative factor is not enough. Each constant
 * therefore provides its own {@link #toBase(double)} / {@link #fromBase(double)}
 * formulas.</p>
 *
 * <pre>{@code
 * double f = Converter.convert(100, TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT); // 212.0
 * }</pre>
 */
public enum TemperatureUnit implements Unit {

    /** Degrees Celsius — the base unit, so conversions are the identity. */
    CELSIUS("°C") {
        @Override
        public double toBase(double value) {
            return value;
        }

        @Override
        public double fromBase(double baseValue) {
            return baseValue;
        }
    },

    /** Degrees Fahrenheit. */
    FAHRENHEIT("°F") {
        @Override
        public double toBase(double value) {
            return (value - 32.0) * 5.0 / 9.0;
        }

        @Override
        public double fromBase(double baseValue) {
            return baseValue * 9.0 / 5.0 + 32.0;
        }
    },

    /** Kelvin. */
    KELVIN("K") {
        @Override
        public double toBase(double value) {
            return value - 273.15;
        }

        @Override
        public double fromBase(double baseValue) {
            return baseValue + 273.15;
        }
    };

    private final String symbol;

    TemperatureUnit(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String symbol() {
        return symbol;
    }
}
