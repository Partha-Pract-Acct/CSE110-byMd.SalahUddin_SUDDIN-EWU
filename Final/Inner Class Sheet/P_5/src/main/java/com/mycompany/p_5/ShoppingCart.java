/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_5;

/**
 *
 * @author HP
 */
public class ShoppingCart {
    class Product {
        String name;
        double price;
        double quantity;
        Product(String name, double price, double quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
        
        double cal() {
            return price * quantity;
        }
    }
}
