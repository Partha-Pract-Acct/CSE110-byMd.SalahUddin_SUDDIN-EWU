/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pricingpolicy;

/**
 *
 * @author HP
 */
public class Product2 {
    
    double basePrice = 35000;
    double vat = 5;
    double discount = 7;
    double totalPrice;
    
    void price() {
        double discountAmount = basePrice * discount / 100;
        double priceAfterDiscount = basePrice - discountAmount;

        double vatAmount = priceAfterDiscount * vat / 100;

        totalPrice = priceAfterDiscount + vatAmount;

        System.out.println("Smartphone Price: " + totalPrice);
    }
}
