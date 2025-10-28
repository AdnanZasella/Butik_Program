package se.chasacademy;

import model.Cart;
import model.Product;

import java.util.List;
import java.util.Scanner;

public class AddProductToCart {

    public void addProductToCart(PredefinedProducts predefinedProducts, Scanner sc, Cart cart) {

        List<Product> products = predefinedProducts.getAllProducts();

        System.out.println("\nAvailable products:");
        for (Product p : products) {
            System.out.printf("%d) %s - %.2f kr%n", p.getProductId(), p.getProductName(), p.getProductPrice());
        }

        System.out.print("Enter product ID to add: ");
        int id = sc.nextInt();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (qty < 1) {
            System.out.println("Invalid quantity, must be at least 1.");
            return;
        }

        Product selected = products.stream()
                .filter(p -> p.getProductId() == id)
                .findFirst()
                .orElse(null);

        if (selected != null) {
            cart.add(selected, qty);
            System.out.println(qty + "x " + selected.getProductName() + " added to cart.");
        } else {
            System.out.println("Invalid product ID.");
        }
    }
}



