package org.example.Strategy.Exporter.Registry;

import org.example.Strategy.Exporter.Enums.OutputFormat;
import org.example.Strategy.Exporter.FormatExport;
import org.example.Strategy.Exporter.implementations.CSVExport;
import org.example.Strategy.Exporter.implementations.JSONExport;
import org.example.Strategy.Exporter.implementations.MDExport;

import java.util.EnumMap;
import java.util.Map;

public class RegistreFormats {
    private final Map<OutputFormat, FormatExport> formats =
            new EnumMap<>(OutputFormat.class);

    public RegistreFormats() {
        formats.put(OutputFormat.CSV , new CSVExport());
        formats.put(OutputFormat.MD , new MDExport());
        formats.put(OutputFormat.JSON , new JSONExport());
    }

    public FormatExport pour(OutputFormat format) {
        return formats.get(format);
    }
}
