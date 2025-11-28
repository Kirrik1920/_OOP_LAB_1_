package org.example.mobile.tariff;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Base class for every mobile tariff the company offers.
 */
public abstract class Tariff {
    private final String name;
    private final BigDecimal monthlyFee;
    private final int includedMinutes;
    private final double includedDataGb;
    private final int includedSms;
    private final int clients;

    protected Tariff(String name,
                     BigDecimal monthlyFee,
                     int includedMinutes,
                     double includedDataGb,
                     int includedSms,
                     int clients) {
        this.name = Objects.requireNonNull(name, "name");
        this.monthlyFee = requireNonNegative(monthlyFee, "monthlyFee");
        this.includedMinutes = requireNonNegative(includedMinutes, "includedMinutes");
        this.includedDataGb = requireNonNegative(includedDataGb, "includedDataGb");
        this.includedSms = requireNonNegative(includedSms, "includedSms");
        this.clients = requireNonNegative(clients, "clients");
    }

    private static BigDecimal requireNonNegative(BigDecimal value, String field) {
        Objects.requireNonNull(value, field);
        if (value.signum() < 0) {
            throw new IllegalArgumentException(field + " must be >= 0");
        }
        return value;
    }

    private static double requireNonNegative(double value, String field) {
        if (value < 0) {
            throw new IllegalArgumentException(field + " must be >= 0");
        }
        return value;
    }

    private static int requireNonNegative(int value, String field) {
        if (value < 0) {
            throw new IllegalArgumentException(field + " must be >= 0");
        }
        return value;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMonthlyFee() {
        return monthlyFee;
    }

    public int getIncludedMinutes() {
        return includedMinutes;
    }

    public double getIncludedDataGb() {
        return includedDataGb;
    }

    public int getIncludedSms() {
        return includedSms;
    }

    public int getClients() {
        return clients;
    }

    public abstract TariffType getType();

    public String describe() {
        return String.format("%s (%s): fee=%s, minutes=%d, data=%.2fGb, sms=%d, clients=%d",
                name, getType(), monthlyFee, includedMinutes, includedDataGb, includedSms, clients);
    }
}

