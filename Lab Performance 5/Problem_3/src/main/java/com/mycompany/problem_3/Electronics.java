/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Electronics extends Product {
    double warrantyCharge;
    
    public Electronics(String productId, String productName, double price, double warrantyCharge) {
        super(productId, productName, price);
        this.warrantyCharge = warrantyCharge;
    }
    
    @Override
    double calculateFinalPrice() {
        return price + warrantyCharge;
    }
}
