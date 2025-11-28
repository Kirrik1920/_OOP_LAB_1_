package org.example.mobile.console;

import org.example.mobile.service.TariffSearchCriteria;
import org.example.mobile.service.TariffService;
import org.example.mobile.tariff.Tariff;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Minimal console-driven interface that exposes the required operations.
 */
public class ConsoleMenu {
    private final TariffService tariffService;
    private final Scanner scanner;

    public ConsoleMenu(TariffService tariffService, Scanner scanner) {
        this.tariffService = tariffService;
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            switch (scanner.nextLine().trim()) {
                case "1" -> listTariffs();
                case "2" -> sortTariffs();
                case "3" -> showTotalClients();
                case "4" -> searchTariffs();
                case "0" -> running = false;
                default -> System.out.println("Невірна команда. Спробуйте ще раз.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Меню тарифів ===");
        System.out.println("1 - Показати всі тарифи");
        System.out.println("2 - Сортувати за абонплатою");
        System.out.println("3 - Загальна кількість клієнтів");
        System.out.println("4 - Пошук у діапазоні параметрів");
        System.out.println("0 - Вихід");
        System.out.print("Ваш вибір: ");
    }

    private void listTariffs() {
        System.out.println("\nТарифи компанії:");
        printTariffs(tariffService.getAllTariffs());
    }

    private void sortTariffs() {
        System.out.println("\nТарифи (сортування за абонплатою):");
        printTariffs(tariffService.sortByMonthlyFee());
    }

    private void showTotalClients() {
        System.out.println("Загальна кількість клієнтів: " + tariffService.getTotalClients());
    }

    private void searchTariffs() {
        System.out.println("\nВведіть мінімальну абонплату (або пропустіть):");
        String minFeeRaw = scanner.nextLine().trim();
        System.out.println("Введіть максимальну абонплату (або пропустіть):");
        String maxFeeRaw = scanner.nextLine().trim();
        System.out.println("Мінімальний інтернет, ГБ (або пропустіть):");
        String minDataRaw = scanner.nextLine().trim();
        System.out.println("Максимальний інтернет, ГБ (або пропустіть):");
        String maxDataRaw = scanner.nextLine().trim();

        TariffSearchCriteria criteria = TariffSearchCriteria.builder()
                .minMonthlyFee(parseBigDecimal(minFeeRaw))
                .maxMonthlyFee(parseBigDecimal(maxFeeRaw))
                .minDataGb(parseDouble(minDataRaw))
                .maxDataGb(parseDouble(maxDataRaw))
                .build();

        List<Tariff> results = tariffService.findByCriteria(criteria);
        if (results.isEmpty()) {
            System.out.println("Нічого не знайдено за вказаними параметрами.");
        } else {
            System.out.println("Знайдені тарифи:");
            printTariffs(results);
        }
    }

    private void printTariffs(List<Tariff> tariffs) {
        tariffs.forEach(tariff -> System.out.println("- " + tariff.describe()));
    }

    private BigDecimal parseBigDecimal(String value) {
        if (value.isEmpty()) {
            return null;
        }
        return new BigDecimal(value);
    }

    private Double parseDouble(String value) {
        if (value.isEmpty()) {
            return null;
        }
        return Double.valueOf(value);
    }
}

