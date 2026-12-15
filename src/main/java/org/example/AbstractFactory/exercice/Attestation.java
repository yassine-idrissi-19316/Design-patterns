package org.example.AbstractFactory.exercice;

public class Attestation {
    private final Header header;
    private final Footer footer;
    private final Date date;
    private final Signature signature;
    public Attestation(FabriqueAttestation att) {
        header = att.createHeader();
        footer = att.createFooter();
        date = att.createDate();
        signature = att.signer();
    }

    public void run() {
        header.writeHeader();
        date.writeDate();
        footer.writeFooter();
        signature.signer();
    }
}
