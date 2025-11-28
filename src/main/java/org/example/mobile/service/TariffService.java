package org.example.mobile.service;

import org.example.mobile.tariff.Tariff;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Provides operations over the collection of tariffs.
 */
public class TariffService {
    private final List<Tariff> tariffs;

    public TariffService(List<Tariff> tariffs) {
        Objects.requireNonNull(tariffs, "tariffs");
        this.tariffs = List.copyOf(tariffs);
    }

    public List<Tariff> getAllTariffs() {
        return Collections.unmodifiableList(tariffs);
    }

    public int getTotalClients() {
        return tariffs.stream()
                .mapToInt(Tariff::getClients)
                .sum();
    }

    public List<Tariff> sortByMonthlyFee() {
        return tariffs.stream()
                .sorted(Comparator.comparing(Tariff::getMonthlyFee))
                .collect(Collectors.toUnmodifiableList());
    }

    public List<Tariff> findByCriteria(TariffSearchCriteria criteria) {
        Objects.requireNonNull(criteria, "criteria");
        List<Tariff> results = new ArrayList<>();
        for (Tariff tariff : tariffs) {
            if (criteria.matches(tariff)) {
                results.add(tariff);
            }
        }
        return results;
    }
}

