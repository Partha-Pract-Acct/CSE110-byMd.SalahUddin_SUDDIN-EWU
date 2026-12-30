/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9;

/**
 *
 * @author HP
 */
public class StudentPackage extends MobilePackage {
    double discount;
    
    public StudentPackage(String name, double monthlyFee, double dataLimit, double callMinute, double discount) {
        super(name, monthlyFee, dataLimit, callMinute);
        this.discount = discount;
    }
    
    @Override
    double calculateMonthlyBill() {
        return (monthlyFee - (monthlyFee * (discount/100)));
    }
}
