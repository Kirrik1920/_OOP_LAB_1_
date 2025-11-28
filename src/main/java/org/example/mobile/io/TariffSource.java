package org.example.mobile.io;

import org.example.mobile.tariff.Tariff;

import java.io.IOException;
import java.util.List;

/**
 * Contract for any source that can supply tariffs to the application.
 */
public interface TariffSource {

    List<Tariff> loadTariffs() throws IOException;
}

