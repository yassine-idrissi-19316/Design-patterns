package org.example.AbstractFactory;

import org.example.AbstractFactory.Products.Types.ProductA;
import org.example.AbstractFactory.Products.Types.ProductB;

public class Client {
    private final ProductA a;
    private final ProductB b;

    public Client(AbstractFactory f) {
        a = f.createProductA();
        b = f.createProductB();
    }

    public void run() {
        a.operationA();
        b.operationB();
    }
}
