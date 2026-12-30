/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_5;

/**
 *
 * @author HP
 */
public class OnlineShoppingDiscount {
    private double amount;
    
    public OnlineShoppingDiscount(double amount) {
        this.amount = amount;
    }
    
    public double calculateDiscount() {
        double totalBill;
        
        if (amount >= 10000)
            totalBill = amount - (amount*0.2);
        else if (amount >= 5000)
            totalBill = amount - (amount*0.1);
        else
            totalBill = amount;
        
        return totalBill;
    }
}
