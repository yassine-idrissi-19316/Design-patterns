package org.example;

import org.example.AbstractFactory.AbstractFactory;
import org.example.AbstractFactory.Client;
import org.example.AbstractFactory.ConcreteFactories.ConcreteFactory1;
import org.example.AbstractFactory.ConcreteFactories.ConcreteFactory2;

public class Main {
    public static void main(String[] args) {
        AbstractFactory af = new ConcreteFactory1();
        Client c = new Client(af);
        c.run();
    }

}