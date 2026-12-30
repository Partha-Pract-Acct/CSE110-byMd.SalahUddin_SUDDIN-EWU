/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class BillingSystem {
    double sandwich = 150;
    double juice = 80;
    double salad = 120;
    double coffee = 100;
    double san, jui, sal, coff;
    
    double bill;
    double dis = 0.1;
    
    BillingSystem(double san, double jui, double sal, double coff) {
        this.san = san;
        this.jui = jui;
        this.sal = sal;
        this.coff = coff;
    }
    
    double cal() throws QuantityException {
        if(san>10 || jui>10 || sal>10 || coff>10) {
            throw new QuantityException("Quantity cannot exceed 10 for any item!");
        }
        else {
            bill = ((sandwich*san) + (juice*jui) + (salad*sal) + (coffee*coff));
            
            if(bill>1000) {
                bill = bill - (bill*dis);
            }
        }
        return bill;
    }
}
