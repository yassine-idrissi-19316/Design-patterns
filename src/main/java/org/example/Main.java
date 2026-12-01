package org.example;

import org.example.Strategy.Caisse.Promotion;
import org.example.Strategy.Caisse.context.Caisse;
import org.example.Strategy.Caisse.implementations.Pourcentage;
import org.example.Strategy.Caisse.implementations.Solde;

public class Main {
    public static void main(String[] args) {
        Promotion solde = new Solde();
        Promotion pourcentage = new Pourcentage(20);
        Caisse caisse = new Caisse(solde);

        double prix_produit_initiale = 250;
        double prix_produit_solde = caisse.calculerPrixReduit(prix_produit_initiale);

        System.out.println("prix apres reduction : " + prix_produit_solde);
    }

}