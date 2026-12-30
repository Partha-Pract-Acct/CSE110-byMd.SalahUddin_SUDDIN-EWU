/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class FoodCorner {

    String name, category;
    double price;

    FoodCorner(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    void display() {
        if (price > 500) {
            price = price+(price*0.1);
            
            System.out.println("Premium Item");
            System.out.println("Item name: " + name);
            System.out.println("Category: " + category);
            System.out.println("Price: " + price);
        }
        else {
            System.out.println("Item name: " + name);
            System.out.println("Category: " + category);
            System.out.println("Price: " + price);
        }
    }
}
