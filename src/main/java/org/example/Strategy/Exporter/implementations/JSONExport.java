package org.example.Strategy.Exporter.implementations;

import org.example.Strategy.Exporter.FormatExport;
import org.example.Strategy.Exporter.pojos.Vente;

import java.util.List;

public class JSONExport implements FormatExport {
    @Override
    public String exporter(List<Vente> ventes) {
        return "Exporting in JSON ...";
    }

    @Override
    public String extension() {
        return ".json";
    }
}
