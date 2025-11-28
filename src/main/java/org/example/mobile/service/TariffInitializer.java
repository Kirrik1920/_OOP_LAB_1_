package org.example.mobile.service;

import org.example.mobile.io.TariffSource;
import org.example.mobile.tariff.Tariff;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * Loads tariffs from the provided source and falls back to defaults when necessary.
 */
public class TariffInitializer {
    private final TariffSource source;
    private final Supplier<List<Tariff>> fallbackSupplier;

    public TariffInitializer(TariffSource source, Supplier<List<Tariff>> fallbackSupplier) {
        this.source = Objects.requireNonNull(source, "source");
        this.fallbackSupplier = Objects.requireNonNull(fallbackSupplier, "fallbackSupplier");
    }

    public List<Tariff> initialize() {
        try {
            List<Tariff> tariffs = source.loadTariffs();
            if (tariffs == null || tariffs.isEmpty()) {
                return fallbackSupplier.get();
            }
            return tariffs;
        } catch (IOException e) {
            return fallbackSupplier.get();
        }
    }
}

