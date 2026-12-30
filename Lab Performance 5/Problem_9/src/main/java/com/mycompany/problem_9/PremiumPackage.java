/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9;

/**
 *
 * @author HP
 */
public class PremiumPackage extends MobilePackage {
    
    public PremiumPackage(String name, double monthlyFee, double dataLimit) {
        super(name, monthlyFee, dataLimit, -1);
    }
    
    @Override
    double calculateMonthlyBill() {
        return monthlyFee;
    }
    
    @Override
    void displayBill() {
        System.out.println("Package Name" + name);
        System.out.println("Monthly fee: " + monthlyFee);
        System.out.println("Data limit: " + dataLimit);
        System.out.println("Minutes: Unlimited");
        System.out.println("Total bill: " + calculateMonthlyBill());
    }
}
