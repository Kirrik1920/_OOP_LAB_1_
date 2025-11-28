package org.example.mobile.io;

import org.example.mobile.tariff.Tariff;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CsvTariffSourceTest {

    @TempDir
    Path tempDir;

    @Test
    void readsTariffsFromCsv() throws IOException {
        Path csv = tempDir.resolve("tariffs.csv");
        Files.writeString(csv, """
                TYPE,NAME,MONTHLY_FEE,MINUTES,DATA_GB,SMS,CLIENTS,EXTRA
                PREPAID,Lite,9.99,50,1.0,25,100,0.5
                POSTPAID,Pro,49.99,2000,100.0,1000,300,12
                """);

        CsvTariffSource source = new CsvTariffSource(csv);
        List<Tariff> tariffs = source.loadTariffs();

        assertEquals(2, tariffs.size());
        assertEquals("Lite", tariffs.get(0).getName());
        assertEquals("Pro", tariffs.get(1).getName());
    }
}

