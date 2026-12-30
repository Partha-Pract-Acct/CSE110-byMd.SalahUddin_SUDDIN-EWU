/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pricingpolicy;

/**
 *
 * @author HP
 */
public class PricingPolicy {

    public static void main(String[] args) {
        
        Product1 p1 = new Product1();
        Product2 p2 = new Product2();
        
        p1.price();
        p2.price();
        
        double total = p1.totalPrice + p2.totalPrice;
        
        System.out.println("Total price: " + total);
    }
}
