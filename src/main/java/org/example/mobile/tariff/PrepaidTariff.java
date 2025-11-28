package org.example.mobile.tariff;

import java.math.BigDecimal;

/**
 * Tariff that expects the client to pay in advance.
 */
public class PrepaidTariff extends Tariff {
    private final BigDecimal perMinuteRate;

    public PrepaidTariff(String name,
                         BigDecimal monthlyFee,
                         int includedMinutes,
                         double includedDataGb,
                         int includedSms,
                         int clients,
                         BigDecimal perMinuteRate) {
        super(name, monthlyFee, includedMinutes, includedDataGb, includedSms, clients);
        if (perMinuteRate == null || perMinuteRate.signum() < 0) {
            throw new IllegalArgumentException("perMinuteRate must be >= 0");
        }
        this.perMinuteRate = perMinuteRate;
    }

    public BigDecimal getPerMinuteRate() {
        return perMinuteRate;
    }

    @Override
    public TariffType getType() {
        return TariffType.PREPAID;
    }

    @Override
    public String describe() {
        return super.describe() + ", extra minute rate=" + perMinuteRate;
    }
}

