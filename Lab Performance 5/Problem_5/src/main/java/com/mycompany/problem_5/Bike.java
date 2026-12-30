/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_5;

/**
 *
 * @author HP
 */
public class Bike extends Vehicle {
    double distance;
    
    public Bike(String vehNumber, String driverName, double baseFare, double distance) {
        super(vehNumber, driverName, baseFare);
        this.distance = distance;
    }
    
    @Override
    double calculateFare() {
        return (baseFare + (distance*10));
    }
}
