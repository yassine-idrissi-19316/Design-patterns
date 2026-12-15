package org.example.AbstractFactory.exercice;

public class FabriqueAttestationFR implements FabriqueAttestation {
    @Override
    public Header createHeader() {
        return new HeaderFR();
    }

    @Override
    public Footer createFooter() {
        return new FooterFR();
    }

    @Override
    public Date createDate() {
        return new DateFR();
    }

    @Override
    public Signature signer() {
        return new SignatureFr();
    }
}
