/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_8;

/**
 *
 * @author HP
 */
public class Van extends RentalVehicle {
    double driverCharge;
    
    public Van(String id, String model, double rentalPricePerDay, double driverCharge) {
        super(id, model, rentalPricePerDay);
        this.driverCharge = driverCharge;
    }
    
    @Override
    double calculateRentalCost(int days) {
        return ((rentalPricePerDay * days) + driverCharge);
    }
}
