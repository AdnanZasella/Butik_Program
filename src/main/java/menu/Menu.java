package menu;

import mockdata.PredefinedProducts;
import model.AddProductToCart;
import model.Cart;
import model.CheckoutService;
import model.RemoveProductFromCart;

import java.util.Scanner;

public class Menu {



    public void menuCase(Scanner sc, Cart cart, PredefinedProducts predefinedProducts, AddProductToCart adder,
                         CheckoutService checkoutService, RemoveProductFromCart removeProductFromCart) {



        while(true){

            programMenu();

            int val = sc.nextInt();

            switch(val){

                case 1:
                    adder.addProductToCart(predefinedProducts, sc, cart);
                break;

                case 2:
                    removeProductFromCart.removeProduct(sc, cart);
                break;

                case 3:
                    System.out.print("Enter your email: ");
                    String email = sc.next();
                    checkoutService.checkout(cart, sc, email);
                break;

                case 4:
                    System.out.println("Exiting Program...");
                return;


            }


        }

    }

    public void programMenu(){

        System.out.println("Choose on of the alternatives:");
        System.out.println("1) Add product to cart");
        System.out.println("2) Remove product from cart");
        System.out.println("3) Checkout product from cart");
        System.out.println("4) Exit");
        System.out.println("");

    }

}
