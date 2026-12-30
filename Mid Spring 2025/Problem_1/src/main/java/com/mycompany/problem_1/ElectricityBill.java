/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class ElectricityBill {
    String name;
    double units, billAmount;
    double energyCharge;
    boolean status;
    double fixedCharge = 30;
    double vat = 0.05;
    double penalty = 0.02;
    
    ElectricityBill(String name, double units, boolean status) {
        this.name = name;
        this.units = units;
        this.status = status;
    }
    
    void calculateBill() {        
        if(units>0 && units<=75) {
            energyCharge = fixedCharge + (units* 4);
        }
        else if(units>=76 && units<=200) {
            energyCharge = fixedCharge + (units* 5.45);
        }
        else if(units>=201 && units<=300) {
            energyCharge = fixedCharge + (units* 5.70);
        }
        else if(units>=301) {
            energyCharge = fixedCharge + (units* 9.30);
        }
        else {
            System.out.println("Invalid units");
        }
        
        billAmount = energyCharge + (energyCharge*vat);
        
        if(status) {
            billAmount = billAmount + (billAmount * penalty);
        }
    }
    
    void displayBill() {
        System.out.println("Customer name: " + name);
        System.out.println("Units consumed: " + units);
        System.out.println("Status: " + status);
        System.out.println("Total bill: " + billAmount);
    }
}
