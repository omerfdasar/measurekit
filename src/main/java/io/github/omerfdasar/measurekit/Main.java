package io.github.omerfdasar.measurekit;

import io.github.omerfdasar.measurekit.math.MathUtils;
import io.github.omerfdasar.measurekit.math.Statistics;
import io.github.omerfdasar.measurekit.unit.Converter;
import io.github.omerfdasar.measurekit.unit.LengthUnit;
import io.github.omerfdasar.measurekit.unit.MassUnit;
import io.github.omerfdasar.measurekit.unit.Quantity;
import io.github.omerfdasar.measurekit.unit.TemperatureUnit;

/**
 * A small runnable demonstration of MeasureKit.
 *
 * <p>MeasureKit is primarily a <em>library</em>, but the JAR manifest declares
 * this class as the {@code Main-Class} so the artifact can also be executed
 * directly to show its features:</p>
 * <pre>{@code
 * java -jar measurekit-1.0.0.jar
 * }</pre>
 */
public final class Main {

    private Main() {
    }

    /**
     * Prints a short tour of the library's capabilities to standard output.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        System.out.println("=== MeasureKit demo ===\n");

        System.out.println("-- Unit conversion --");
        System.out.printf("100 m       = %.2f ft%n",
                Converter.convert(100, LengthUnit.METER, LengthUnit.FOOT));
        System.out.printf("10 kg       = %.2f lb%n",
                Converter.convert(10, MassUnit.KILOGRAM, MassUnit.POUND));
        System.out.printf("100 °C      = %.2f °F%n",
                Converter.convert(100, TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT));

        Quantity<LengthUnit> marathon = Quantity.of(42.195, LengthUnit.KILOMETER);
        System.out.printf("Marathon    = %s = %.2f mi%n%n",
                marathon, marathon.in(LengthUnit.MILE));

        System.out.println("-- Statistics --");
        double[] data = {4, 8, 15, 16, 23, 42};
        System.out.printf("data        = %s%n", java.util.Arrays.toString(data));
        System.out.printf("mean        = %.2f%n", Statistics.mean(data));
        System.out.printf("median      = %.2f%n", Statistics.median(data));
        System.out.printf("std dev     = %.2f%n", Statistics.sampleStandardDeviation(data));
        System.out.printf("90th pctile = %.2f%n%n", Statistics.percentile(90, data));

        System.out.println("-- Math utilities --");
        System.out.printf("gcd(48, 36) = %d%n", MathUtils.gcd(48, 36));
        System.out.printf("lcm(4, 6)   = %d%n", MathUtils.lcm(4, 6));
        System.out.printf("10!         = %d%n", MathUtils.factorial(10));
        System.out.printf("isPrime(97) = %b%n", MathUtils.isPrime(97));
    }
}
