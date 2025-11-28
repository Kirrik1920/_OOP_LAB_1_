package org.example.mobile.service;

import org.example.mobile.tariff.PostpaidTariff;
import org.example.mobile.tariff.PrepaidTariff;
import org.example.mobile.tariff.Tariff;

import java.math.BigDecimal;
import java.util.List;

/**
 * Provides default tariffs when no external data source is available.
 */
public final class TariffFixtures {
    private TariffFixtures() {
    }

    public static List<Tariff> defaultTariffs() {
        return List.of(
                new PrepaidTariff("Start 10", new BigDecimal("10.00"), 100, 2.0, 50, 1_200,
                        new BigDecimal("0.25")),
                new PrepaidTariff("Tourist 20", new BigDecimal("20.00"), 250, 5.0, 100, 860,
                        new BigDecimal("0.18")),
                new PostpaidTariff("Business 55", new BigDecimal("55.00"), 2000, 50.0, 1000, 645,
                        24),
                new PostpaidTariff("Unlimited 70", new BigDecimal("70.00"), 5000, 200.0, 2000, 410,
                        12)
        );
    }
}

