/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_3;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class HospitalBill {
    String name;
    double dailyCharge;
    double days;
    
    HospitalBill(String name, double dailyCharge, double days) {
        this.name = name;
        this.dailyCharge = dailyCharge;
        this.days = days;
    }
    
    void bill() {
        double bill = dailyCharge*days;
        double service = bill * 0.08;
        double total = bill + service;
        
        if(total>=20000) {
            try {
                FileWriter f = new FileWriter("patients.txt", true);
                
                f.write("Patient name: " + name + "\n" +
                        "Days: " + days + "\n" +
                        "Total Bill: " + total);
                System.out.println("Patient information added successfully!");
                f.close();
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("Total bill is below 20000. Patient information not stored.");
        }
    }
}
