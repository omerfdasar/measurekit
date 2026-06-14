# MeasureKit

A lightweight, dependency-free Java library for **unit conversion** (length,
mass, temperature) and common **statistics / math utilities**.

[![Build & Publish](https://github.com/omerfdasar/measurekit/actions/workflows/publish.yml/badge.svg)](https://github.com/omerfdasar/measurekit/actions/workflows/publish.yml)

- **Group ID:** `io.github.omerfdasar`
- **Artifact ID:** `measurekit`
- **Version:** `1.0.0`
- **License:** MIT
- **Requires:** Java 17 or newer

---

## Features

| Area | What you get |
|------|--------------|
| **Unit conversion** | `LengthUnit`, `MassUnit`, `TemperatureUnit` + a type-safe `Converter` |
| **Fluent quantities** | Immutable `Quantity<U>` value type (`Quantity.of(5, KILOMETER).in(MILE)`) |
| **Statistics** | `mean`, `median`, `min`, `max`, `range`, population & sample variance / std-dev, `percentile` |
| **Math utilities** | `gcd`, `lcm`, `factorial`, `isPrime`, `clamp`, `round` |

Conversions are routed through a single **base unit** per dimension (metre,
kilogram, Celsius), and the `Converter` API uses a generic bound so mixing
dimensions is a **compile-time error**, not a runtime surprise.

---

## Installation

MeasureKit is published to **GitHub Packages**. Add the repository and the
dependency to your build, then authenticate (GitHub Packages requires a token
even for public packages — see [Authentication](#authentication)).

### Maven

```xml
<repositories>
  <repository>
    <id>github</id>
    <url>https://maven.pkg.github.com/omerfdasar/measurekit</url>
  </repository>
</repositories>

<dependencies>
  <dependency>
    <groupId>io.github.omerfdasar</groupId>
    <artifactId>measurekit</artifactId>
    <version>1.0.0</version>
  </dependency>
</dependencies>
```

### Gradle (Kotlin DSL)

```kotlin
repositories {
    maven {
        url = uri("https://maven.pkg.github.com/omerfdasar/measurekit")
        credentials {
            username = providers.gradleProperty("gpr.user").get()
            password = providers.gradleProperty("gpr.token").get()
        }
    }
}

dependencies {
    implementation("io.github.omerfdasar:measurekit:1.0.0")
}
```

### Authentication

Create a GitHub [personal access token](https://github.com/settings/tokens)
with the **`read:packages`** scope, then add a server entry to your
`~/.m2/settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <id>github</id>
      <username>YOUR_GITHUB_USERNAME</username>
      <password>YOUR_PERSONAL_ACCESS_TOKEN</password>
    </server>
  </servers>
</settings>
```

The `<id>github</id>` must match the `<repository>` id above.

### Use the JAR directly (no build tool)

Download `measurekit-1.0.0.jar` from the
[Releases](https://github.com/omerfdasar/measurekit/releases) page and put it
on your classpath:

```bash
javac -cp measurekit-1.0.0.jar MyApp.java
java  -cp .:measurekit-1.0.0.jar MyApp
```

The JAR is also runnable as a self-contained demo:

```bash
java -jar measurekit-1.0.0.jar
```

---

## Usage examples

```java
import io.github.omerfdasar.measurekit.unit.*;
import io.github.omerfdasar.measurekit.math.*;

// --- Unit conversion ---
double feet = Converter.convert(100, LengthUnit.METER, LengthUnit.FOOT);   // 328.08
double lbs  = Converter.convert(10, MassUnit.KILOGRAM, MassUnit.POUND);    // 22.05
double f    = Converter.convert(100, TemperatureUnit.CELSIUS,
                                     TemperatureUnit.FAHRENHEIT);          // 212.0

// --- Fluent, immutable quantities ---
Quantity<LengthUnit> marathon = Quantity.of(42.195, LengthUnit.KILOMETER);
double miles = marathon.in(LengthUnit.MILE);            // 26.22
Quantity<LengthUnit> inMiles = marathon.to(LengthUnit.MILE);

// --- Statistics ---
double[] data = {4, 8, 15, 16, 23, 42};
double mean   = Statistics.mean(data);                  // 18.0
double median = Statistics.median(data);                // 15.5
double stdDev = Statistics.sampleStandardDeviation(data);
double p90    = Statistics.percentile(90, data);

// --- Math utilities ---
long gcd   = MathUtils.gcd(48, 36);     // 12
long fact  = MathUtils.factorial(10);   // 3628800
boolean pr = MathUtils.isPrime(97);     // true
double r   = MathUtils.round(3.14159, 2); // 3.14
```

---

## Building from source

```bash
git clone https://github.com/omerfdasar/measurekit.git
cd measurekit
mvn clean verify      # compiles, runs tests, builds the JAR(s)
java -jar target/measurekit-1.0.0.jar
```

This produces three artifacts in `target/`:

- `measurekit-1.0.0.jar` — the library (with a runnable `Main-Class`)
- `measurekit-1.0.0-sources.jar` — source attachment
- `measurekit-1.0.0-javadoc.jar` — generated API docs

---

## Publishing a new version

1. Bump `<version>` in `pom.xml`.
2. Commit and push to `main`.
3. Create a **GitHub Release** (tag e.g. `v1.0.1`). The
   [`Build & Publish`](.github/workflows/publish.yml) workflow runs the tests
   and deploys the artifacts to GitHub Packages automatically.

---

## License

Released under the [MIT License](LICENSE).
