package org.example.AbstractFactory.exercice;

public class FabriqueAttestationAng implements FabriqueAttestation {
    @Override
    public Header createHeader() {
        return new HeaderAng();
    }

    @Override
    public Footer createFooter() {
        return new FooterAng();
    }

    @Override
    public Date createDate() {
        return new DateAng();
    }

    @Override
    public Signature signer() {
        return new SignatureAng();
    }
}
