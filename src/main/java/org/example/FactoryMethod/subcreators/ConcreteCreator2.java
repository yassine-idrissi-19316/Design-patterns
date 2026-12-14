package org.example.FactoryMethod.subcreators;

import org.example.FactoryMethod.Creator;
import org.example.FactoryMethod.Product;
import org.example.FactoryMethod.subproducts.ConcreteProduct1;
import org.example.FactoryMethod.subproducts.ConcreteProduct2;

public class ConcreteCreator2 extends Creator {
    @Override
    public Product factoryMethod() {
        return new ConcreteProduct2();
    }
}
