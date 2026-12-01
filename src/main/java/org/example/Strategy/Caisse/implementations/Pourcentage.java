package org.example.Strategy.Caisse.implementations;

import org.example.Strategy.Caisse.Promotion;

public class Pourcentage implements Promotion {
    private final double valeur;

    public Pourcentage(double valeur) {
        if(valeur < 0 || valeur > 100) {
            throw new IllegalArgumentException("pourcentage invalide");
        }
        this.valeur = valeur;
    }


    @Override
    public double calculerPrixReduit(double prix) {
        return prix - prix*valeur / 100;
    }
}
