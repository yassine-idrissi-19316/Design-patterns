package org.example.AbstractFactory;

import org.example.AbstractFactory.Products.Types.ProductA;
import org.example.AbstractFactory.Products.Types.ProductB;

public interface AbstractFactory {
    ProductA createProductA();
    ProductB createProductB();
}
