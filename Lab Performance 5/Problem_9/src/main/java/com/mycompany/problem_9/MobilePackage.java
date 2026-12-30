/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9;

/**
 *
 * @author HP
 */
public class MobilePackage {
    String name;
    double monthlyFee, dataLimit, callMinutes;
    
    MobilePackage(String name, double monthlyFee, double dataLimit, double callMinutes) {
        this.name = name;
        this.monthlyFee = monthlyFee;
        this.dataLimit = dataLimit;
        this.callMinutes = callMinutes;
    }
    
    double calculateMonthlyBill() {
        return monthlyFee;
    }
    
    void displayBill() {
        System.out.println("Package Name: " + name);
        System.out.println("Monthly fee: " + monthlyFee);
        System.out.println("Data limit: " + dataLimit);
        System.out.println("Minutes: " + callMinutes);
        System.out.println("Total bill: " + calculateMonthlyBill());
    }
}
