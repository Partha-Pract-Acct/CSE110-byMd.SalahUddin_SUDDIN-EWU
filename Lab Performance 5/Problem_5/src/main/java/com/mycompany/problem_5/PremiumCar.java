/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_5;

/**
 *
 * @author HP
 */
public class PremiumCar extends Vehicle {
    double distance, additionalCharge = 200;
    
    public PremiumCar(String vehNumber, String driverName, double baseFare, double distance) {
        super(vehNumber, driverName, baseFare);
        this.distance = distance;
    }
    
    @Override
    double calculateFare() {
        return (baseFare + (distance*30) + additionalCharge);
    }
}
