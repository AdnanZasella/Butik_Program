package se.chasacademy;

import model.Cart;

import java.util.Scanner;

public class RemoveProductFromCart {

    public void removeProduct(Scanner sc, Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\nItems in cart:");
        System.out.println(cart.toPrettyLines());

        System.out.print("\nEnter product ID to remove: ");
        int id = safeNextInt(sc);

        System.out.print("Enter quantity to remove: ");
        int qty = safeNextInt(sc);

        boolean removed = cart.removeQuantityByProductId(id, qty);
        System.out.println(removed ? "Removed " + qty + " items." : "Product not found.");
    }

    private int safeNextInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine(); // släng felaktig input
            System.out.print("Please enter a number: ");
        }
        int v = sc.nextInt();
        sc.nextLine(); // rensa newline
        return v;
    }
}
