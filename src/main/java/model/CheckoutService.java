package se.chasacademy;

import discount.DiscountPolicy;
import model.Cart;
import model.Receipt;

import java.util.Scanner;

public class CheckoutService {

    private final Notification notificationService;

    public CheckoutService(Notification notificationService) {
        this.notificationService = notificationService;
    }

    public void checkout(Cart cart, Scanner sc, String customerEmail) {
        double subtotal = cart.subtotalCents() / 100.0;

        double discountPercent = 0;
        System.out.print("Enter discount percentage (0 for none): ");
        if (sc.hasNextDouble()) {
            discountPercent = sc.nextDouble();
            sc.nextLine(); // rensa newline
        } else {
            sc.nextLine(); // rensa felaktig input
            System.out.println("Invalid input, applying 0% discount.");
        }

        // Säkerställ giltig rabatt
        if (discountPercent < 0) discountPercent = 0;
        if (discountPercent > 100) discountPercent = 100;

        DiscountPolicy discount = new DiscountPolicy(discountPercent);
        double discountedTotal = discount.applyDiscount(subtotal);

        Receipt receipt = new Receipt();
        receipt.printReceipt(cart, discountedTotal);

        cart.clear();
        System.out.println("Thank you for your purchase!");

        // Enkel felhantering för e-post
        if (customerEmail == null || customerEmail.isBlank()) {
            System.out.println("Warning: No email provided, cannot send notification.");
        } else {
            notificationService.notifyCustomer(customerEmail,
                    "Your purchase of " + discountedTotal + " kr is complete!");
        }
    }

}
