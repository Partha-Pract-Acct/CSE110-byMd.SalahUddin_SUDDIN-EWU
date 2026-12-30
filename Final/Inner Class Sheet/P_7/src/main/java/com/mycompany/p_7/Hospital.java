/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_7;

/**
 *
 * @author HP
 */
public class Hospital {
    String hosName;
    Hospital(String hosName) {
        this.hosName = hosName;
    }
    
    class Patient {
        String name;
        double dailyCharge;
        double stay;
        Patient(String name, double dailyCharge, double stay) {
            this.name = name;
            this.dailyCharge = dailyCharge;
            this.stay = stay;
        }
        
        double cal() {
            return dailyCharge * stay;
        }
    }
}
