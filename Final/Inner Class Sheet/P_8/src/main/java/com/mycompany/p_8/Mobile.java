/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_8;

/**
 *
 * @author HP
 */
public class Mobile {
    String number;
    Mobile(String number) {
        this.number = number;
    }
    
    class Recharge {
        double amount;
        double vat;
        Recharge(double amount, double vat) {
            this.amount = amount;
            this.vat = vat;
        }
        
        double cal() {
            return amount + (amount*vat/100);
        }
    }
}
