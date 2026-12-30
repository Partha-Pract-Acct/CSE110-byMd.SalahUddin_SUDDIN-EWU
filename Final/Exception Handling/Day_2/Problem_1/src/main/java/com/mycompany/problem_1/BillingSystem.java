/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class BillingSystem {
    double base = 12;
    double perKm = 0.05;
    
    double bill, weight, distance;
    
    BillingSystem(double weight, double distance) {
        this.weight = weight;
        this.distance = distance;
    }
    
    void cal() throws OverweightCargoException, ExceedsDistanceException {
        if(weight>40) {
            throw new OverweightCargoException("Too High Weight");
        }
        
        if(distance>5000) {
            throw new ExceedsDistanceException("Too Much Distance!");
        }
        
        if(weight<40 && distance<5000) {
            bill = ((weight*base) + (distance*perKm));
            System.out.println("Total Bill: " + bill);
        }
    }
}
