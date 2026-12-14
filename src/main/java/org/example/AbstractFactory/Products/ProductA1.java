package org.example.AbstractFactory.Products;
import org.example.AbstractFactory.Products.Types.ProductA;

public class ProductA1 implements ProductA {

    @Override
    public void operationA() {
        System.out.println("operation A 1");
    }
}
