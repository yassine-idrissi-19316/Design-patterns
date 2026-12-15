package org.example.AbstractFactory.exercice;


public interface FabriqueAttestation {
    Header createHeader();
    Footer createFooter();
    Date createDate();
    Signature signer();
}
