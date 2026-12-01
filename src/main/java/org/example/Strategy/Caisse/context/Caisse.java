package org.example.Strategy.Caisse.context;

import org.example.Strategy.Caisse.Promotion;

public class Caisse {
    private Promotion promotion;

    public Caisse (Promotion promotion) {
        this.promotion = promotion;
    }

    public void changerPromotion(Promotion promotion) {
        this.promotion = promotion;
    }

    public double calculerPrixReduit(double prix) {
        return promotion.calculerPrixReduit(prix);
    }
}
