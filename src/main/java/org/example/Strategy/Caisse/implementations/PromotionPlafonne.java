package org.example.Strategy.Caisse.implementations;

import org.example.Strategy.Caisse.Promotion;

public class PromotionPlafonne implements Promotion {
    private final double pourcentage;
    private final double plafond;
    public PromotionPlafonne(double pourcentage, double plafond) {
        this.pourcentage = pourcentage;
        if(pourcentage < 0 || pourcentage > 100) {
            throw new IllegalArgumentException("pourcentage invalide");
        }
        this.plafond = plafond;
        if(plafond < 0) {
            throw new IllegalArgumentException("plafond invalide");
        }
    }

    @Override
    public double calculerPrixReduit(double prix) {
        double remise = prix * pourcentage/100;
        if(remise >= plafond) {
            return prix - plafond;
        } else {
            return prix - remise;
        }
    }
}
