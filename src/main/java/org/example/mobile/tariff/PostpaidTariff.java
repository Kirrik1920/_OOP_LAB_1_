package org.example.mobile.tariff;

import java.math.BigDecimal;

/**
 * Tariff that invoices customers at the end of the billing period.
 */
public class PostpaidTariff extends Tariff {
    private final int contractTermMonths;

    public PostpaidTariff(String name,
                          BigDecimal monthlyFee,
                          int includedMinutes,
                          double includedDataGb,
                          int includedSms,
                          int clients,
                          int contractTermMonths) {
        super(name, monthlyFee, includedMinutes, includedDataGb, includedSms, clients);
        if (contractTermMonths <= 0) {
            throw new IllegalArgumentException("contractTermMonths must be > 0");
        }
        this.contractTermMonths = contractTermMonths;
    }

    public int getContractTermMonths() {
        return contractTermMonths;
    }

    @Override
    public TariffType getType() {
        return TariffType.POSTPAID;
    }

    @Override
    public String describe() {
        return super.describe() + ", contract=" + contractTermMonths + " months";
    }
}

