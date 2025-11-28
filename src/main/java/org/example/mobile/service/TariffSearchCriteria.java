package org.example.mobile.service;

import org.example.mobile.tariff.Tariff;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Encapsulates the filtering parameters supplied by the user.
 */
public final class TariffSearchCriteria {
    private final BigDecimal minMonthlyFee;
    private final BigDecimal maxMonthlyFee;
    private final Integer minMinutes;
    private final Integer maxMinutes;
    private final Double minDataGb;
    private final Double maxDataGb;

    private TariffSearchCriteria(Builder builder) {
        this.minMonthlyFee = builder.minMonthlyFee;
        this.maxMonthlyFee = builder.maxMonthlyFee;
        this.minMinutes = builder.minMinutes;
        this.maxMinutes = builder.maxMinutes;
        this.minDataGb = builder.minDataGb;
        this.maxDataGb = builder.maxDataGb;
    }

    public boolean matches(Tariff tariff) {
        return minMonthlyFee().map(min -> tariff.getMonthlyFee().compareTo(min) >= 0).orElse(true)
                && maxMonthlyFee().map(max -> tariff.getMonthlyFee().compareTo(max) <= 0).orElse(true)
                && minMinutes().map(min -> tariff.getIncludedMinutes() >= min).orElse(true)
                && maxMinutes().map(max -> tariff.getIncludedMinutes() <= max).orElse(true)
                && minDataGb().map(min -> tariff.getIncludedDataGb() >= min).orElse(true)
                && maxDataGb().map(max -> tariff.getIncludedDataGb() <= max).orElse(true);
    }

    public Optional<BigDecimal> minMonthlyFee() {
        return Optional.ofNullable(minMonthlyFee);
    }

    public Optional<BigDecimal> maxMonthlyFee() {
        return Optional.ofNullable(maxMonthlyFee);
    }

    public Optional<Integer> minMinutes() {
        return Optional.ofNullable(minMinutes);
    }

    public Optional<Integer> maxMinutes() {
        return Optional.ofNullable(maxMinutes);
    }

    public Optional<Double> minDataGb() {
        return Optional.ofNullable(minDataGb);
    }

    public Optional<Double> maxDataGb() {
        return Optional.ofNullable(maxDataGb);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private BigDecimal minMonthlyFee;
        private BigDecimal maxMonthlyFee;
        private Integer minMinutes;
        private Integer maxMinutes;
        private Double minDataGb;
        private Double maxDataGb;

        private Builder() {
        }

        public Builder minMonthlyFee(BigDecimal minMonthlyFee) {
            this.minMonthlyFee = minMonthlyFee;
            return this;
        }

        public Builder maxMonthlyFee(BigDecimal maxMonthlyFee) {
            this.maxMonthlyFee = maxMonthlyFee;
            return this;
        }

        public Builder minMinutes(Integer minMinutes) {
            this.minMinutes = minMinutes;
            return this;
        }

        public Builder maxMinutes(Integer maxMinutes) {
            this.maxMinutes = maxMinutes;
            return this;
        }

        public Builder minDataGb(Double minDataGb) {
            this.minDataGb = minDataGb;
            return this;
        }

        public Builder maxDataGb(Double maxDataGb) {
            this.maxDataGb = maxDataGb;
            return this;
        }

        public TariffSearchCriteria build() {
            return new TariffSearchCriteria(this);
        }
    }
}

