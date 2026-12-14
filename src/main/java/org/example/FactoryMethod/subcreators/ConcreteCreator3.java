package org.example.FactoryMethod.subcreators;

import org.example.FactoryMethod.Creator;
import org.example.FactoryMethod.Product;
import org.example.FactoryMethod.subproducts.ConcreteProduct3;

public class ConcreteCreator3 extends Creator {
    @Override
    public Product factoryMethod() {
        return new ConcreteProduct3();
    }
}
