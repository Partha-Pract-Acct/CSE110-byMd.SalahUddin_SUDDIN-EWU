/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class ElectricityBillCalculator {
    private String name;
    private double unit;
    
    public ElectricityBillCalculator(String name, double unit) {
        this.name = name;
        this.unit = unit;
    }
    
    public double bill() {
        double totalBill;
        
        if (unit<=100 && unit>= 0)
            totalBill = unit*5;
        else if (unit<=200 && unit>=101)
            totalBill = unit*7;
        else
            totalBill = unit*10;
        
        return totalBill;
    }
}
