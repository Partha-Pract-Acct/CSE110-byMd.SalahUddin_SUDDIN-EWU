/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_10;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class RestaurantOrderSystem {
    String[] menue = {"Burger", "Pizza", "Pasta"};
    ArrayList<String> order = new ArrayList<String>();
    
    void displayMenu() {
        for(String itme:menue) {
            System.out.println(itme);
        }
    }
    
    void order(String food) {
        order.add(food);
        System.out.println(food + "ordered");
    }
    
    void removeFood(String food) {
        order.remove(food);
        System.out.println("Item removed successfully");
    }
    
    void show() {
        System.out.println("Orders: " + order);
        System.out.println("Total items: " + order.size());
    }
}
