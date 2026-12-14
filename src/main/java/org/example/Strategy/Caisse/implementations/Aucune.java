package org.example.Strategy.Caisse.implementations;

import org.example.Strategy.Caisse.Promotion;

public class Aucune implements Promotion {

    @Override
    public double calculerPrixReduit(double prix) {
        return prix;
    }
}
