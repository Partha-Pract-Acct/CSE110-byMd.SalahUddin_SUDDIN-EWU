/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class ExpressOrder extends FoodOrder {
    double expressCharge;
    
    public ExpressOrder(String id, String name, double price, double deliveryDistance, double expressCharge) {
        super(id, name, price, deliveryDistance);
        this.expressCharge = expressCharge;
    }
    
    @Override
    double calculateTotalCost() {
        return price + (deliveryDistance * expressCharge);
    }
}
