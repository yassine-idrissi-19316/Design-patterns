package org.example.AbstractFactory.ConcreteFactories;


import org.example.AbstractFactory.AbstractFactory;
import org.example.AbstractFactory.Products.ProductB2;
import org.example.AbstractFactory.Products.Types.ProductA;
import org.example.AbstractFactory.Products.Types.ProductB;
import org.example.AbstractFactory.Products.ProductA2;

public class ConcreteFactory2 implements AbstractFactory {

    @Override
    public ProductA createProductA() {
        return new ProductA2();
    }

    @Override
    public ProductB createProductB() {
        return new ProductB2();
    }
}
