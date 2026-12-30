/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Grocery extends Product {
    public Grocery(String productId, String productName, double price) {
        super(productId, productName, price);
    }
    
    @Override
    double calculateFinalPrice() {
        return price + (price * 10 / 100);
    }
}
