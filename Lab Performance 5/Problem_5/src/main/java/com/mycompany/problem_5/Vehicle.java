/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_5;

/**
 *
 * @author HP
 */
public class Vehicle {
    String vehNumber, driverName;
    double baseFare;
    
    Vehicle(String vehNumber, String driverName, double baseFare) {
        this.vehNumber = vehNumber;
        this.driverName = driverName;
        this.baseFare = baseFare;
    }
    
    double calculateFare() {
        return baseFare;
    }
    
    void displayBill() {
        System.out.println("Vehicle Number: " + vehNumber);
        System.out.println("Driver Name " + driverName);
        System.out.println("Total Fare: " + calculateFare());
    }
}
