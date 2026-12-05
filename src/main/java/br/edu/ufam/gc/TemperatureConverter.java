package br.edu.ufam.gc;

/** Conversões de temperatura usadas na demonstração do pipeline. */
public final class TemperatureConverter {
    private TemperatureConverter() {
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }
}

