package org.example.FactoryMethod.subproducts;

import org.example.FactoryMethod.Product;

public class ConcreteProduct2 implements Product {
    @Override
    public void operationProduct() {
        System.out.println("this is operation of product 2");
    }
}
