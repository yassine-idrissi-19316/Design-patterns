package org.example;

import org.example.FactoryMethod.Creator;
import org.example.FactoryMethod.subcreators.ConcreteCreator1;
import org.example.FactoryMethod.subcreators.ConcreteCreator2;
import org.example.FactoryMethod.subcreators.ConcreteCreator3;

public class Main {
    public static void main(String[] args) {
        Creator c1 = new ConcreteCreator1();
        Creator c2 = new ConcreteCreator2();
        c1.operation();
        c2.operation();
        // ici j vais définir un nv cas pour bien toucher la souplesse
        // du pattern.
        Creator c3 = new ConcreteCreator3();
        c3.operation();
    }

}