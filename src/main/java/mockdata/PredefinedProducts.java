package se.chasacademy;

import model.Product;

import java.util.List;

public class PredefinedProducts {

    public List<Product> getAllProducts() {
        return List.of(
                new Product("Chocolate", 7.0, 1),
                new Product("Soda", 5.9, 2),
                new Product("Pizza", 10.9, 3),
                new Product("Fries", 15.0, 4),
                new Product("Candy", 3.25, 5)
        );
    }
}