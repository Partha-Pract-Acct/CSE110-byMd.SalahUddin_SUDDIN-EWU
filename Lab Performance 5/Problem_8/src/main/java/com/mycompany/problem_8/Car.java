/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_8;

/**
 *
 * @author HP
 */
public class Car extends RentalVehicle {
    double insuranceCharge;
    
    public Car(String id, String model, double rentalPricePerDay, double insuranceCharge) {
        super(id, model, rentalPricePerDay);
        this.insuranceCharge = insuranceCharge;
    }
    
    @Override
    double calculateRentalCost(int days) {
        return ((rentalPricePerDay * days) + insuranceCharge);
    }
}
