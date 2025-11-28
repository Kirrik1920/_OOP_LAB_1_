package org.example.mobile.service;

import org.example.mobile.io.TariffSource;
import org.example.mobile.tariff.PrepaidTariff;
import org.example.mobile.tariff.Tariff;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class TariffInitializerTest {

    private final Tariff fallbackTariff = new PrepaidTariff("Fallback", new BigDecimal("5"), 50,
            1, 25, 100, new BigDecimal("0.4"));

    @Test
    void returnsDataFromSourceWhenAvailable() throws IOException {
        TariffSource source = Mockito.mock(TariffSource.class);
        when(source.loadTariffs()).thenReturn(List.of(fallbackTariff));

        TariffInitializer initializer = new TariffInitializer(source, () -> List.of());

        assertEquals(1, initializer.initialize().size());
    }

    @Test
    void fallsBackWhenSourceEmpty() throws IOException {
        TariffSource source = Mockito.mock(TariffSource.class);
        when(source.loadTariffs()).thenReturn(Collections.emptyList());

        TariffInitializer initializer = new TariffInitializer(source, () -> List.of(fallbackTariff));

        assertEquals(List.of(fallbackTariff), initializer.initialize());
    }

    @Test
    void fallsBackWhenSourceThrows() throws IOException {
        TariffSource source = Mockito.mock(TariffSource.class);
        when(source.loadTariffs()).thenThrow(new IOException("broken"));

        TariffInitializer initializer = new TariffInitializer(source, () -> List.of(fallbackTariff));

        assertEquals(List.of(fallbackTariff), initializer.initialize());
    }
}

