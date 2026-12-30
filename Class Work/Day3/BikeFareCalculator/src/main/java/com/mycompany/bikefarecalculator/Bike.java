/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bikefarecalculator;

/**
 *
 * @author HP
 */
public class Bike {
    private double baseFare;
    private double farePerKm;
    
    private double km;
    
    public Bike(double baseFare, double farePerKm, double km) {
        this.baseFare = baseFare;
        this.farePerKm = farePerKm;
        this.km = km;
    }
    
    public double calculateFare() {
        double total = baseFare + (km * farePerKm);
        
        if (km <= 10)
            return total;
        else
            return total = total - (total * 0.1);
    }
}
