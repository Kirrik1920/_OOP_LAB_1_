package org.example.mobile.service;

import org.example.mobile.tariff.PostpaidTariff;
import org.example.mobile.tariff.PrepaidTariff;
import org.example.mobile.tariff.Tariff;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TariffServiceTest {

    private final List<Tariff> tariffs = List.of(
            new PrepaidTariff("Lite", new BigDecimal("10"), 100, 1.5, 50, 1000, new BigDecimal("0.3")),
            new PostpaidTariff("Max", new BigDecimal("40"), 2000, 30, 500, 700, 12),
            new PrepaidTariff("Plus", new BigDecimal("25"), 500, 10, 100, 500, new BigDecimal("0.2"))
    );

    private final TariffService service = new TariffService(tariffs);

    @Test
    void countsTotalClients() {
        assertEquals(2200, service.getTotalClients());
    }

    @Test
    void sortsByMonthlyFeeAscending() {
        List<Tariff> sorted = service.sortByMonthlyFee();
        assertEquals("Lite", sorted.get(0).getName());
        assertEquals("Max", sorted.get(2).getName());
    }

    @Test
    void findsTariffsByCriteria() {
        TariffSearchCriteria criteria = TariffSearchCriteria.builder()
                .minMonthlyFee(new BigDecimal("15"))
                .maxMonthlyFee(new BigDecimal("30"))
                .minDataGb(5.0)
                .build();

        List<Tariff> results = service.findByCriteria(criteria);
        assertEquals(1, results.size());
        assertEquals("Plus", results.get(0).getName());
    }

    @Test
    void returnsAllWhenCriteriaEmpty() {
        List<Tariff> results = service.findByCriteria(TariffSearchCriteria.builder().build());
        assertEquals(tariffs.size(), results.size());
        assertTrue(results.containsAll(tariffs));
    }
}

