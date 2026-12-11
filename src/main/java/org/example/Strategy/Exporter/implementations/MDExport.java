package org.example.Strategy.Exporter.implementations;

import org.example.Strategy.Exporter.FormatExport;
import org.example.Strategy.Exporter.pojos.Vente;

import java.util.List;

public class MDExport implements FormatExport {
    @Override
    public String exporter(List<Vente> ventes) {
        return "Exporting in MD ...";
    }

    @Override
    public String extension() {
        return ".md";
    }
}
