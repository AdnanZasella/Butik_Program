package se.chasacademy;

public class Receipt {

    public void printReceipt(Cart cart, double discountedTotal) {
        System.out.println("----- Receipt -----");
        for (Cart.Line line : cart.lines()) {
            Product product = line.product();
            int qty = line.quantity();
            double price = product.getProductPrice() * qty;
            System.out.printf("%s x%d - %.2f kr%n", product.getProductName(), qty, price);
        }
        System.out.println("------------------");
        System.out.printf("Total after discount: %.2f kr%n", discountedTotal);
        System.out.println("------------------");
    }
}
