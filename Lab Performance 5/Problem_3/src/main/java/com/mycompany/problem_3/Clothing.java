/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Clothing extends Product {
    double discount;
    
    public Clothing(String productId, String productName, double price, double discount) {
        super(productId, productName, price);
        this.discount = discount;
    }
    
    @Override
    double calculateFinalPrice() {
        return (price-(price*discount/100));
    }
}
