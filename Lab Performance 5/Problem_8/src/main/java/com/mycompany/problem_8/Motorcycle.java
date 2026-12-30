/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_8;

/**
 *
 * @author HP
 */
public class Motorcycle extends RentalVehicle {
    double helmetCharge;
    
    public Motorcycle(String id, String model, double rentalPricePerDay, double helmetCharge) {
        super(id, model, rentalPricePerDay);
        this.helmetCharge = helmetCharge;
    }
    
    @Override
    double calculateRentalCost(int days) {
        return ((rentalPricePerDay * days) + helmetCharge);
    }
}
