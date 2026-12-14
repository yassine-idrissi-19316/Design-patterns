package org.example.FactoryMethod;

public abstract class Creator {
    public abstract Product factoryMethod();
    public void operation() {
        Product p = this.factoryMethod();
        p.operationProduct();
    }
}
