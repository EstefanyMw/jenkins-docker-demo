package com.exemplo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ConversorTest {

    @Test
    void fParaC() {
        assertEquals(0.0, Conversor.fahrenheitParaCelsius(32), 0.001);
        assertEquals(100.0, Conversor.fahrenheitParaCelsius(212), 0.001);
    }

    @Test
    void cParaF() {
        assertEquals(32.0, Conversor.celsiusParaFahrenheit(0), 0.001);
        assertEquals(212.0, Conversor.celsiusParaFahrenheit(100), 0.001);
    }
}
