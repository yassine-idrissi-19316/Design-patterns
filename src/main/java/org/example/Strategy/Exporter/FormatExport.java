package org.example.Strategy.Exporter;

import org.example.Strategy.Exporter.pojos.Vente;

import java.util.List;

public interface FormatExport {
    String exporter(List<Vente> ventes);
    String extension();
}
