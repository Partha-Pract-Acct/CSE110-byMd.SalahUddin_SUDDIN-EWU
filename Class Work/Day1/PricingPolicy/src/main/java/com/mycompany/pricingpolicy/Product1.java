/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pricingpolicy;

/**
 *
 * @author HP
 */
public class Product1 {
    
    double basePrice = 50000;
    double vat = 10;
    double discount = 5;
    double totalPrice;
    
    void price() {
        double discountAmount = basePrice * discount / 100;
        double priceAfterDiscount = basePrice - discountAmount;

        double vatAmount = priceAfterDiscount * vat / 100;

        totalPrice = priceAfterDiscount + vatAmount;

        System.out.println("Laptop Price: " + totalPrice);
        
    }
}
