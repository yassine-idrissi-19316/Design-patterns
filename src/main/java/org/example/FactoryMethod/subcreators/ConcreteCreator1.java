package org.example.FactoryMethod.subcreators;

import org.example.FactoryMethod.Creator;
import org.example.FactoryMethod.Product;
import org.example.FactoryMethod.subproducts.ConcreteProduct1;

public class ConcreteCreator1 extends Creator {
    @Override
    public Product factoryMethod() {
        return new ConcreteProduct1();
    }
}
