package org.example.AbstractFactory.ConcreteFactories;

import org.example.AbstractFactory.AbstractFactory;
import org.example.AbstractFactory.Products.ProductA1;
import org.example.AbstractFactory.Products.ProductB1;
import org.example.AbstractFactory.Products.Types.ProductA;
import org.example.AbstractFactory.Products.Types.ProductB;

public class ConcreteFactory1 implements AbstractFactory {
    @Override
    public ProductA createProductA() {
        return new ProductA1();
    }

    @Override
    public ProductB createProductB() {
        return new ProductB1();
    }
}
