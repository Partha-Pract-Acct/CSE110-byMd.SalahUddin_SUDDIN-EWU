/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_5;

/**
 *
 * @author HP
 */
public class P_5 {

    public static void main(String[] args) {
        ShoppingCart s = new ShoppingCart();
        
        ShoppingCart.Product p = s.new Product("Laptop", 55000, 2);
        
        System.out.println("Product: " + p.name);
        System.out.println("Price: " + p.price);
        System.out.println("Quantity: " + p.quantity);
        System.out.println("Total Bill: " + p.cal());
    }
}
