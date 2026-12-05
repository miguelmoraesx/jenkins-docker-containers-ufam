package br.edu.ufam.gc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TemperatureConverterTest {
    private static final double TOLERANCE = 0.000_001;

    @Test
    @DisplayName("32 °F correspondem a 0 °C")
    void convertsFreezingPointFromFahrenheitToCelsius() {
        assertEquals(0.0, TemperatureConverter.fahrenheitToCelsius(32.0), TOLERANCE);
    }

    @Test
    @DisplayName("212 °F correspondem a 100 °C")
    void convertsBoilingPointFromFahrenheitToCelsius() {
        assertEquals(100.0, TemperatureConverter.fahrenheitToCelsius(212.0), TOLERANCE);
    }

    @Test
    @DisplayName("0 °C correspondem a 32 °F")
    void convertsFreezingPointFromCelsiusToFahrenheit() {
        assertEquals(32.0, TemperatureConverter.celsiusToFahrenheit(0.0), TOLERANCE);
    }

    @Test
    @DisplayName("100 °C correspondem a 212 °F")
    void convertsBoilingPointFromCelsiusToFahrenheit() {
        assertEquals(212.0, TemperatureConverter.celsiusToFahrenheit(100.0), TOLERANCE);
    }
}

