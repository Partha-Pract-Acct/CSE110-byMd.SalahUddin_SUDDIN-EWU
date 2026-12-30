/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class ShoppingCart {
    ArrayList<String> product = new ArrayList<String>();
    
    public void addStudent(String name) {
        product.add(name);
        System.out.println("Product added successfully");
    }
    
    public void removeProduct(String name) {
        if(product.remove(name))
            System.out.println("Product removed successfully");
        else
            System.out.println("Product not found");
    }
    
    public void displayCart() {
        System.out.println("Present students: ");
        
        for(String product:product) {
            System.out.println(product);
        }
        System.out.println("Total present: " + product.size());
    }
}
