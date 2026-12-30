/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Courier {
    double charge = 50;
    double perKg;
    
    Courier(double perKg) {
        this.perKg = perKg;
    }
    
    void calculation() throws OverWeightException {
        if(perKg>25) {
            throw new OverWeightException("Your Weight Exceed our Limit...Sorry Overweight");
        }
        else {
            double bill = perKg*charge;
            System.out.println("Total Bill: " + bill);
        }
    }
}
