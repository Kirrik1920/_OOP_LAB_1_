package org.example;

import org.example.mobile.console.ConsoleMenu;
import org.example.mobile.io.CsvTariffSource;
import org.example.mobile.io.TariffSource;
import org.example.mobile.service.TariffFixtures;
import org.example.mobile.service.TariffInitializer;
import org.example.mobile.service.TariffService;
import org.example.mobile.tariff.Tariff;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Path csvPath = Path.of("src", "main", "resources", "tariffs.csv");
        TariffSource source = new CsvTariffSource(csvPath);
        TariffInitializer initializer = new TariffInitializer(source, TariffFixtures::defaultTariffs);

        List<Tariff> tariffs = initializer.initialize();
        TariffService service = new TariffService(tariffs);

        ConsoleMenu menu = new ConsoleMenu(service, new Scanner(System.in));
        menu.start();
    }
}