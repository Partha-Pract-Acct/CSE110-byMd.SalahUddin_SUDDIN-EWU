/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4;

/**
 *
 * @author HP
 */
public class InPatient extends Patient {
    double roomCharge, bedCharge;
    
    public InPatient(String id, String name, double age, double admissionFee, double roomCharge, double bedCharge) {
        super(id, name, age, admissionFee);
        this.roomCharge = roomCharge;
        this.bedCharge = bedCharge;
    }
    
    @Override
    double calculateFee() {
        return (admissionFee + roomCharge + bedCharge);
    }
}
