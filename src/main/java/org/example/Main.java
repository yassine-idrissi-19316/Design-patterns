package org.example;

import org.example.AbstractFactory.exercice.*;

public class Main {
    public static void main(String[] args) {
        FabriqueAttestation ar_att = new FabriqueAttestationAR();
        FabriqueAttestation fr_att = new FabriqueAttestationFR();
        FabriqueAttestation ang_att = new FabriqueAttestationAng();
        Attestation client = new Attestation(ar_att);
        // client.run();
        // ici je change la famille (flexibilité de abstact factoryy)
        client = new Attestation(ang_att);
        client.run();
    }

}