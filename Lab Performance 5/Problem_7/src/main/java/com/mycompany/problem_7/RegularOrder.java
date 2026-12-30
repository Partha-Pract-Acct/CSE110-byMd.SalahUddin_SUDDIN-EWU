/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class RegularOrder extends FoodOrder {
    double deliveryCharge;
    
    public RegularOrder(String id, String name, double price, double deliveryDistance, double deliveryCharge) {
        super(id, name, price, deliveryDistance);
        this.deliveryCharge = deliveryCharge;
    }
    
    @Override
    double calculateTotalCost() {
        return price + (deliveryDistance * deliveryCharge);
    }
}
