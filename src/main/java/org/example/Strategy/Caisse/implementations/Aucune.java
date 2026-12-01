package org.example.Strategy.Caisse.implementations;

import org.example.Strategy.Caisse.Promotion;

public class Aucune implements Promotion {
    @Override
    public String afficher() {
        return "aucune promotion n'est appliqué, le prix reste le meme";
    }

    @Override
    public double calculerPrixReduit(double prix) {
        return prix;
    }
}
