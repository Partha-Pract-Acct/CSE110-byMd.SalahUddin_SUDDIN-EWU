/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taxifarecalculator;

/**
 *
 * @author HP
 */
public class Taxi {
    private double baseFare;
    private double farePerKm;
    
    private double km;
    
    public Taxi(double baseFare, double farePerKm, double km) {
        this.baseFare = baseFare;
        this.farePerKm = farePerKm;
        
        this.km = km;
    }
    
    public double calculateFare() {
        double totalFare = baseFare + (km * farePerKm);
        
        if (km < 11)
            return totalFare;
        else
            return totalFare = totalFare - (totalFare * 0.1);
    }
}
