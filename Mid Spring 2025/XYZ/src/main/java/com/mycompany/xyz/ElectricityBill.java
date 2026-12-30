/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.xyz;

/**
 *
 * @author HP
 */
public class ElectricityBill {
    String name;
    double units;
    double billAmount;
    double initital = 30;
    boolean status;
    double afterVat;
    
    ElectricityBill(String name, double units, boolean status) {
        this.name = name;
        this.units = units;
        this.status = status;
    }
    
    double calculateBill() {
        double total;
        //double afterVat;
        
        if(units>=0 && units<=75) {
            total = initital + (units*4);
            afterVat = total + (total*0.05);
        }
        else if(units>=76 && units<=200) {
            total = initital + (units*5.45);
            afterVat = total + (total*0.05);
        }
        else if(units>=201 && units<=300) {
            total = initital + (units*5.70);
            afterVat = total + (total*0.05);
        }
        else if(units>=301) {
            total = initital + (units*9.30);
            afterVat = total + (total*0.05);
        }
        else {
            System.out.println("Invalid units");
        }
        return afterVat;
    }
    
    void displayBill() {
        double a = calculateBill();
        
        if(status) {
            double fnl = a + (a*0.02);
            System.out.println("Bill: " + fnl);
        }
        else {
            System.out.println("Bill: " + a);
        }
    }
}
