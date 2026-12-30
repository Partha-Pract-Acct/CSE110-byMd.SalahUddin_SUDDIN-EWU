/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class PremiumOrder extends FoodOrder {
    double deliveryCharge, freeDeliveryLimit = 500;
    
    public PremiumOrder(String id, String name, double price, double deliveryDistance, double deliveryCharge) {
        super(id, name, price, deliveryDistance);
        this.deliveryCharge = deliveryCharge;
    }
    
    @Override
    double calculateTotalCost() {
        if(price >= freeDeliveryLimit)
            return price;
        else
            return (price + (deliveryDistance * deliveryCharge));
    }
}
