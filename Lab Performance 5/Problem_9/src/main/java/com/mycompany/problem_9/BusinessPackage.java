/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9;

/**
 *
 * @author HP
 */
public class BusinessPackage extends MobilePackage {
    double additionalData;
    
    public BusinessPackage(String name, double monthlyFee, double dataLimit, double callMinute, double additionalData) {
        super(name, monthlyFee, dataLimit, callMinute);
        this.additionalData = additionalData;
    }
    
    @Override
    void displayBill() {
        System.out.println("Package Name" + name);
        System.out.println("Monthly fee: " + monthlyFee);
        System.out.println("Data limit: " + (dataLimit + additionalData));
        System.out.println("Minutes: " + callMinutes);
        System.out.println("Total bill: " + calculateMonthlyBill());
    }
}
