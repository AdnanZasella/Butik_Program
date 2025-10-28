package se.chasacademy;

import menu.Menu;
import mockdata.PredefinedProducts;
import model.AddProductToCart;
import model.Cart;
import model.CheckoutService;
import model.RemoveProductFromCart;
import notifications.ConsoleSender;
import notifications.Notification;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();
        PredefinedProducts predefinedProducts = new PredefinedProducts();
        AddProductToCart adder = new AddProductToCart();
        Notification notificationService = new Notification(new ConsoleSender());
        CheckoutService checkoutService = new CheckoutService(notificationService);
        RemoveProductFromCart removeProductFromCart = new RemoveProductFromCart();
        Menu menu = new Menu();

        menu.menuCase(sc, cart, predefinedProducts, adder, checkoutService, removeProductFromCart);

    }
}