package org.example.Strategy.Caisse.implementations;

import org.example.Strategy.Caisse.Promotion;

public class Fixe implements Promotion {
    private final double valeur;

    public Fixe(double valeur) {
        if(valeur <= 0) {
            throw new IllegalArgumentException("valeur de promotion n'est pas strictement positive");
        }
        this.valeur = valeur;
    }

    @Override
    public double calculerPrixReduit(double prix) {
        return Math.max(0,prix - valeur);
    }
}
