/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_8;

/**
 *
 * @author HP
 */
public class RentalVehicle {
    String id, model;
    double rentalPricePerDay;
    
    RentalVehicle(String id, String model, double rentalPricePerDay) {
        this.id = id;
        this.model = model;
        this.rentalPricePerDay = rentalPricePerDay;
    }
    
    double calculateRentalCost(int days) {
        return rentalPricePerDay * days;
    }
    
    void displayDetails(int days) {
        System.out.println("Vehicle ID: " + id);
        System.out.println("Model: " + model);
        System.out.println("Rental Price Per Day: " + rentalPricePerDay);
        System.out.println("Total rental cost: " + calculateRentalCost(days));
    }
}
