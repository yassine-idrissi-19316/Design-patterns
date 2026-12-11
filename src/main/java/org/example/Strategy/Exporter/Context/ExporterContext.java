package org.example.Strategy.Exporter.Context;

import org.example.Strategy.Exporter.Enums.OutputFormat;
import org.example.Strategy.Exporter.FormatExport;
import org.example.Strategy.Exporter.Registry.RegistreFormats;
import org.example.Strategy.Exporter.pojos.Vente;

import java.util.List;

public class ExporterContext {
    RegistreFormats registre = new RegistreFormats();

    public String exporter(OutputFormat format, List<Vente> ventes) {
        FormatExport export = registre.pour(format);
        return export.exporter(ventes);
    }

    public String trouver(String format) {
        OutputFormat enumFormat = OutputFormat.valueOf(format);
        FormatExport export = registre.pour(enumFormat);
        return export.extension();
    }
}
