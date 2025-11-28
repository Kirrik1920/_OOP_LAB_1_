package org.example.mobile.service;

import org.example.mobile.tariff.PrepaidTariff;
import org.example.mobile.tariff.Tariff;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TariffSearchCriteriaTest {

    private final Tariff tariff = new PrepaidTariff("Test", new BigDecimal("15"), 300,
            5.5, 100, 200, new BigDecimal("0.2"));

    @Test
    void matchesTariffWithinRange() {
        TariffSearchCriteria criteria = TariffSearchCriteria.builder()
                .minMonthlyFee(new BigDecimal("10"))
                .maxMonthlyFee(new BigDecimal("20"))
                .minMinutes(100)
                .maxMinutes(400)
                .minDataGb(1.0)
                .maxDataGb(10.0)
                .build();

        assertTrue(criteria.matches(tariff));
    }

    @Test
    void refusesTariffOutsideRange() {
        TariffSearchCriteria criteria = TariffSearchCriteria.builder()
                .minMonthlyFee(new BigDecimal("30"))
                .build();

        assertFalse(criteria.matches(tariff));
    }
}

