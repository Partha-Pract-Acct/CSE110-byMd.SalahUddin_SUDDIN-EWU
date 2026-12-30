/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class FoodOrder {
    String id, name;
    double price, deliveryDistance;
    
    FoodOrder(String id, String name, double price, double deliveryDistance) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.deliveryDistance = deliveryDistance;
    }
    
    double calculateTotalCost() {
        return price;
    }
    
    void displayInfo() {
        System.out.println("Order Id: " + id);
        System.out.println("Customer Name: " + name);
        System.out.println("Food Price: " + price);
        System.out.println("Total bioll: " + calculateTotalCost());
    }
}
