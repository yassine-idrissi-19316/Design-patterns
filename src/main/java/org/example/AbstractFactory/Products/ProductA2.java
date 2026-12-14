package org.example.AbstractFactory.Products;
import org.example.AbstractFactory.Products.Types.ProductA;

public class ProductA2 implements ProductA {

    @Override
    public void operationA() {
        System.out.println("operation A 2");
    }
}
