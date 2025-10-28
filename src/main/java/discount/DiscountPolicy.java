package se.chasacademy;

public class DiscountPolicy {

    private final double percentage; // t.ex. 10 = 10%

    public DiscountPolicy(double percentage) {
        this.percentage = percentage;
    }

    public double applyDiscount(double total) {
        if (percentage <= 0) return total;
        return total - (total * (percentage / 100.0));
    }
}
