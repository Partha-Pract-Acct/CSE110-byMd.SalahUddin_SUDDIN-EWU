/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_1;

/**
 *
 * @author HP
 */
public class Solve {
    String name;
    double units;
    double bill;
    
    Solve(String name, double units) {
        this.name = name;
        this.units = units;
    }
    
    double BillingSystem() throws UnitException {
        if(units<0 || units>500) {
            throw new UnitException("Units cannot be less then 0 or more than 500");
        }
        else {
            if(units>0 && units<=100) {
                bill = (units*5);
            }
            else if(units>=101 && units<=200) {
                bill = (units*7);
            }
            else if(units>=201 && units<=250) {
                bill = (units*10);
            }
            else {
                double tBill = (units*10);
                double vBill = tBill*0.05;
                bill = tBill + vBill;
            }
        }
        return bill + (bill*0.05) + 200;
    }
}
