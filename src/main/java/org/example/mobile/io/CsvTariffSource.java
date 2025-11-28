package org.example.mobile.io;

import org.example.mobile.tariff.PostpaidTariff;
import org.example.mobile.tariff.PrepaidTariff;
import org.example.mobile.tariff.Tariff;
import org.example.mobile.tariff.TariffType;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads tariffs from a CSV file located in the project resources.
 * Expected format:
 * TYPE,NAME,MONTHLY_FEE,MINUTES,DATA_GB,SMS,CLIENTS,EXTRA
 */
public class CsvTariffSource implements TariffSource {
    private final Path csvPath;

    public CsvTariffSource(Path csvPath) {
        this.csvPath = csvPath;
    }

    @Override
    public List<Tariff> loadTariffs() throws IOException {
        List<Tariff> tariffs = new ArrayList<>();
        if (!Files.exists(csvPath)) {
            return tariffs;
        }

        List<String> lines = Files.readAllLines(csvPath);
        for (String rawLine : lines) {
            String line = rawLine.trim();
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("TYPE")) {
                continue;
            }
            String[] tokens = line.split(",");
            if (tokens.length < 8) {
                continue;
            }
            TariffType type = TariffType.valueOf(tokens[0].trim().toUpperCase());
            String name = tokens[1].trim();
            BigDecimal monthlyFee = new BigDecimal(tokens[2].trim());
            int minutes = Integer.parseInt(tokens[3].trim());
            double dataGb = Double.parseDouble(tokens[4].trim());
            int sms = Integer.parseInt(tokens[5].trim());
            int clients = Integer.parseInt(tokens[6].trim());
            String extra = tokens[7].trim();

            Tariff tariff = switch (type) {
                case PREPAID -> new PrepaidTariff(name, monthlyFee, minutes, dataGb, sms, clients,
                        new BigDecimal(extra));
                case POSTPAID -> new PostpaidTariff(name, monthlyFee, minutes, dataGb, sms, clients,
                        Integer.parseInt(extra));
            };
            tariffs.add(tariff);
        }
        return tariffs;
    }
}

