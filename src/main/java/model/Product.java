package se.chasacademy;

public class Product {

    private String productName;
    private double productPrice;
    private int productId;

    public Product(String productName, double productPrice, int productId) {
        this.productName = productName;
        this.productPrice = Math.max(productPrice, 0); // säkerställer >=0
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public long priceCents() {
        return Math.round(productPrice * 100);
    }

    public String priceStr() {
        return String.format("%.2f kr", productPrice);
    }

}
