/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question_1;

/**
 *
 * @author HP
 */
public class LongHaulTruck extends Vehicle {
    double distance, fuel;
    
    public LongHaulTruck(String id, String name, double base, double distance, double fuel) {
        super(id, name, base);
        this.distance = distance;
        this.fuel = fuel;
    }
    
    @Override
    double cal() {
        double total;
        total = base+(distance*fuel);
        return total;
    }
}
