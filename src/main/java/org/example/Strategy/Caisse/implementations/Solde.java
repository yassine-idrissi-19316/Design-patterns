package org.example.Strategy.Caisse.implementations;

import org.example.Strategy.Caisse.Promotion;

public class Solde implements Promotion {
    @Override
    public double calculerPrixReduit(double prix) {
        return prix/2;
    }
}
