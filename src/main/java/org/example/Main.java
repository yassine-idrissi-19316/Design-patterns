package org.example;

import org.example.Strategy.Caisse.Promotion;
import org.example.Strategy.Caisse.context.Caisse;
import org.example.Strategy.Caisse.implementations.Pourcentage;
import org.example.Strategy.Caisse.implementations.Solde;
import org.example.Strategy.Exporter.Enums.OutputFormat;
import org.example.Strategy.Exporter.FormatExport;
import org.example.Strategy.Exporter.Registry.RegistreFormats;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Promotion solde = new Solde();
        Promotion pourcentage = new Pourcentage(20);
        Caisse caisse = new Caisse(solde);

        double prix_produit_initiale = 250;
        double prix_produit_solde = caisse.calculerPrixReduit(prix_produit_initiale);

        System.out.println("prix apres reduction : " + prix_produit_solde);

        RegistreFormats registre = new RegistreFormats();
        FormatExport format = registre.pour(OutputFormat.MD);
        System.out.println(format.exporter(List.of()));
    }

}