/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_3;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class Product {
    String name;
    double price;
    double quantity;
    
    Product(String name, double price, double quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    void cal() {
        double subtotal = price*quantity;
        double vat = subtotal*0.15;
        double total = subtotal + vat;
        
        if(total > 10000) {
            try {
                FileWriter f = new FileWriter("product.txt", true);
                
                f.write("Product Name: " + name + "\n" +
                        "Quantity:" + quantity + "\n" +
                        "Total bill: " + total);
                f.close();
                System.out.println("Product stored successfully");
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("Total Payable is not above 10000");
        }
    }
}
