package org.example.AbstractFactory.exercice;

public class FabriqueAttestationAR implements FabriqueAttestation {
    @Override
    public Header createHeader() {
        return new HeaderAR();
    }

    @Override
    public Footer createFooter() {
        return new FooterAR();
    }

    @Override
    public Date createDate() {
        return new DateAR();
    }

    @Override
    public Signature signer() {
        return new SignatureAr();
    }
}
